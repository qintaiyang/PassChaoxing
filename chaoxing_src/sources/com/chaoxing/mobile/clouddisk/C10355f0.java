package com.chaoxing.mobile.clouddisk;

import ae.C0133a;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.reader.CReader;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41243d;
import p584ft.C33161u;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10355f0 {
    /* renamed from: A0 */
    public static boolean m39435A0(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("doc", lowerCase) || C26117w.m106852d("docx", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B0 */
    public static boolean m39437B0(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name)) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("rar", lowerCase) || C26117w.m106852d("zip", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: C */
    public static int m39438C(String extInfo) {
        try {
            return new JSONObject(extInfo).optInt("type", -1);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: D */
    public static int m39440D(Context context, AttCloudDiskFile cloudFile) {
        int iLastIndexOf;
        String suffix = cloudFile.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = cloudFile.getName();
            if (C33960f.m137137m(name) && (iLastIndexOf = name.lastIndexOf(C3734b.f7400h)) >= 0) {
                String strSubstring = name.substring(iLastIndexOf + 1);
                if (C33960f.m137137m(strSubstring)) {
                    suffix = strSubstring;
                }
            }
        }
        if (C26117w.m106867s(suffix)) {
            return C8207R.drawable.icon_att_default_cloudfile;
        }
        String lowerCase = suffix.toLowerCase();
        return (C26117w.m106852d("ppt", lowerCase) || C26117w.m106852d("pptx", lowerCase) || C26117w.m106852d("pptm", lowerCase)) ? C8207R.drawable.icon_att_ppt : (C26117w.m106852d("doc", lowerCase) || C26117w.m106852d("docx", lowerCase)) ? C8207R.drawable.icon_att_word : (C26117w.m106852d("rar", lowerCase) || C26117w.m106852d("zip", lowerCase)) ? C8207R.drawable.icon_att_zip : (C26117w.m106852d("jpg", lowerCase.toLowerCase()) || C26117w.m106852d("png", lowerCase.toLowerCase()) || C26117w.m106852d("jpeg", lowerCase.toLowerCase()) || C26117w.m106852d("psd", lowerCase.toLowerCase()) || C26117w.m106852d("tiff", lowerCase.toLowerCase()) || C26117w.m106852d("gif", lowerCase.toLowerCase()) || C26117w.m106852d("bmp", lowerCase.toLowerCase()) || C26117w.m106852d("heic", lowerCase)) ? C8207R.drawable.icon_att_pic : (C26117w.m106852d("mp4", lowerCase.toLowerCase()) || C26117w.m106852d("3gp", lowerCase.toLowerCase()) || C26117w.m106852d("avi", lowerCase.toLowerCase()) || C26117w.m106852d("rmvb", lowerCase.toLowerCase()) || C26117w.m106852d("rm", lowerCase.toLowerCase()) || C26117w.m106852d("asf", lowerCase.toLowerCase()) || C26117w.m106852d("divx", lowerCase.toLowerCase()) || C26117w.m106852d("mpg", lowerCase.toLowerCase()) || C26117w.m106852d("mpeg", lowerCase.toLowerCase()) || C26117w.m106852d("mpe", lowerCase.toLowerCase()) || C26117w.m106852d("mkv", lowerCase.toLowerCase()) || C26117w.m106852d("vob", lowerCase.toLowerCase()) || C26117w.m106852d("flv", lowerCase.toLowerCase()) || C26117w.m106852d("m4v", lowerCase.toLowerCase()) || C26117w.m106852d("mov", lowerCase.toLowerCase()) || C26117w.m106852d("f4v", lowerCase.toLowerCase()) || C26117w.m106852d("wmv", lowerCase.toLowerCase())) ? C8207R.drawable.ic_video_file : (C26117w.m106852d("mp3", lowerCase.toLowerCase()) || C26117w.m106852d("wav", lowerCase.toLowerCase()) || C26117w.m106852d("ogg", lowerCase.toLowerCase()) || C26117w.m106852d("amr", lowerCase.toLowerCase()) || C26117w.m106852d("mp3pro", lowerCase.toLowerCase()) || C26117w.m106852d("ra", lowerCase.toLowerCase()) || C26117w.m106852d("rma", lowerCase.toLowerCase()) || C26117w.m106852d("real", lowerCase.toLowerCase()) || C26117w.m106852d("midi", lowerCase.toLowerCase()) || C26117w.m106852d("mid", lowerCase.toLowerCase()) || C26117w.m106852d("mod", lowerCase.toLowerCase()) || C26117w.m106852d("flac", lowerCase.toLowerCase()) || C26117w.m106852d("ape", lowerCase.toLowerCase()) || C26117w.m106852d("aac", lowerCase.toLowerCase()) || C26117w.m106852d("aiff", lowerCase.toLowerCase()) || C26117w.m106852d("m4a", lowerCase.toLowerCase()) || C26117w.m106852d("wav", lowerCase.toLowerCase()) || C26117w.m106852d("wma", lowerCase.toLowerCase())) ? C8207R.drawable.ic_audio_file : C26117w.m106852d("pdf", lowerCase) ? C8207R.drawable.icon_att_pdf : C26117w.m106852d("epub", lowerCase) ? C8207R.drawable.icon_att_epub : (C26117w.m106852d("xlsx", lowerCase) || C26117w.m106852d("xls", lowerCase) || C26117w.m106852d("xlsm", lowerCase) || C26117w.m106852d("xltm", lowerCase) || C26117w.m106852d("xlsb", lowerCase)) ? C8207R.drawable.icon_att_excel : C26117w.m106852d("txt", lowerCase) ? C8207R.drawable.icon_att_txt : C26117w.m106852d("pdz", lowerCase) ? C8207R.drawable.icon_att_pdz : (C26117w.m106852d("que", lowerCase) || C26117w.m106852d("ti", lowerCase)) ? C8207R.drawable.ic_que_file : C8207R.drawable.icon_att_default_cloudfile;
    }

    /* renamed from: D0 */
    public static void m39441D0(final Context context, String path, String fileType) {
        m39443E0(context, path, fileType, null);
    }

    /* renamed from: E0 */
    public static void m39443E0(final Context context, String path, String fileType, YunPanAnalysis yunPanAnalysis) {
        m39439C0(context, null, path, fileType, yunPanAnalysis);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m39444F(Context context, YunPan yunPan) {
        String strSubstring;
        int iLastIndexOf;
        if (C26117w.m106867s(yunPan.getSuffix())) {
            String name = yunPan.getName();
            if (!C33960f.m137137m(name) || (iLastIndexOf = name.lastIndexOf(C3734b.f7400h)) < 0) {
                strSubstring = null;
            } else {
                strSubstring = name.substring(iLastIndexOf + 1);
                if (!C33960f.m137137m(strSubstring)) {
                }
            }
        } else {
            strSubstring = yunPan.getSuffix();
        }
        if (C26117w.m106867s(strSubstring)) {
            return C8207R.drawable.ic_default_file;
        }
        String lowerCase = strSubstring.toLowerCase();
        return (C26117w.m106852d("ppt", lowerCase) || C26117w.m106852d("pptx", lowerCase) || C26117w.m106852d("pptm", lowerCase)) ? C8207R.drawable.ic_ppt_file : (C26117w.m106852d("doc", lowerCase) || C26117w.m106852d("docx", lowerCase)) ? C8207R.drawable.ic_word_file : (C26117w.m106852d("rar", lowerCase) || C26117w.m106852d("zip", lowerCase)) ? C8207R.drawable.ic_rar_file : (C26117w.m106852d("jpg", lowerCase.toLowerCase()) || C26117w.m106852d("png", lowerCase.toLowerCase()) || C26117w.m106852d("jpeg", lowerCase.toLowerCase()) || C26117w.m106852d("psd", lowerCase.toLowerCase()) || C26117w.m106852d("tiff", lowerCase.toLowerCase()) || C26117w.m106852d("gif", lowerCase.toLowerCase()) || C26117w.m106852d("bmp", lowerCase.toLowerCase()) || C26117w.m106852d("heic", lowerCase)) ? C8207R.drawable.ic_picture_file : (C26117w.m106852d("mp4", lowerCase.toLowerCase()) || C26117w.m106852d("3gp", lowerCase.toLowerCase()) || C26117w.m106852d("avi", lowerCase.toLowerCase()) || C26117w.m106852d("rmvb", lowerCase.toLowerCase()) || C26117w.m106852d("rm", lowerCase.toLowerCase()) || C26117w.m106852d("asf", lowerCase.toLowerCase()) || C26117w.m106852d("divx", lowerCase.toLowerCase()) || C26117w.m106852d("mpg", lowerCase.toLowerCase()) || C26117w.m106852d("mpeg", lowerCase.toLowerCase()) || C26117w.m106852d("mpe", lowerCase.toLowerCase()) || C26117w.m106852d("mkv", lowerCase.toLowerCase()) || C26117w.m106852d("vob", lowerCase.toLowerCase()) || C26117w.m106852d("flv", lowerCase.toLowerCase()) || C26117w.m106852d("m4v", lowerCase.toLowerCase()) || C26117w.m106852d("mov", lowerCase.toLowerCase()) || C26117w.m106852d("f4v", lowerCase.toLowerCase()) || C26117w.m106852d("wmv", lowerCase.toLowerCase())) ? C8207R.drawable.ic_video_file : (C26117w.m106852d("mp3", lowerCase.toLowerCase()) || C26117w.m106852d("wav", lowerCase.toLowerCase()) || C26117w.m106852d("ogg", lowerCase.toLowerCase()) || C26117w.m106852d("amr", lowerCase.toLowerCase()) || C26117w.m106852d("mp3pro", lowerCase.toLowerCase()) || C26117w.m106852d("ra", lowerCase.toLowerCase()) || C26117w.m106852d("rma", lowerCase.toLowerCase()) || C26117w.m106852d("real", lowerCase.toLowerCase()) || C26117w.m106852d("midi", lowerCase.toLowerCase()) || C26117w.m106852d("mid", lowerCase.toLowerCase()) || C26117w.m106852d("mod", lowerCase.toLowerCase()) || C26117w.m106852d("flac", lowerCase.toLowerCase()) || C26117w.m106852d("ape", lowerCase.toLowerCase()) || C26117w.m106852d("aac", lowerCase.toLowerCase()) || C26117w.m106852d("aiff", lowerCase.toLowerCase()) || C26117w.m106852d("m4a", lowerCase.toLowerCase()) || C26117w.m106852d("wav", lowerCase.toLowerCase()) || C26117w.m106852d("wma", lowerCase.toLowerCase())) ? C8207R.drawable.ic_audio_file : C26117w.m106852d("pdf", lowerCase) ? C8207R.drawable.ic_pdf_file : C26117w.m106852d("epub", lowerCase) ? C8207R.drawable.ic_epub_file : (C26117w.m106852d("xlsx", lowerCase) || C26117w.m106852d("xls", lowerCase) || C26117w.m106852d("xlsm", lowerCase) || C26117w.m106852d("xltm", lowerCase) || C26117w.m106852d("xlsb", lowerCase)) ? C8207R.drawable.ic_excel_file : C26117w.m106852d("txt", lowerCase) ? C8207R.drawable.ic_txt_file : C26117w.m106852d("pdz", lowerCase) ? C8207R.drawable.ic_pdz_file : (C26117w.m106852d("que", lowerCase) || C26117w.m106852d("ti", lowerCase)) ? C8207R.drawable.ic_que_file : C8207R.drawable.ic_default_file;
    }

    /* renamed from: K */
    public static boolean m39452K(File file) {
        if (file == null) {
            return false;
        }
        String name = file.getName();
        String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        if (!C26117w.m106867s(strSubstring)) {
            String lowerCase = strSubstring.toLowerCase();
            if (C26117w.m106852d("ppt", lowerCase) || C26117w.m106852d("pptx", lowerCase) || C26117w.m106852d("doc", lowerCase) || C26117w.m106852d("docx", lowerCase) || C26117w.m106852d("xlsx", lowerCase) || C26117w.m106852d("xls", lowerCase) || C26117w.m106852d("xlsm", lowerCase) || C26117w.m106852d("xltm", lowerCase) || C26117w.m106852d("xlsb", lowerCase) || C26117w.m106852d("pdf", lowerCase) || C26117w.m106852d("epub", lowerCase) || C26117w.m106852d("txt", lowerCase) || C26117w.m106852d("pdz", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m39453L(Context context, YunPan yunPan) {
        String strSubstring;
        int iLastIndexOf;
        if (C26117w.m106867s(yunPan.getSuffix())) {
            String name = yunPan.getName();
            if (!C33960f.m137137m(name) || (iLastIndexOf = name.lastIndexOf(C3734b.f7400h)) < 0) {
                strSubstring = null;
            } else {
                strSubstring = name.substring(iLastIndexOf + 1);
                if (!C33960f.m137137m(strSubstring)) {
                }
            }
        } else {
            strSubstring = yunPan.getSuffix();
        }
        if (C26117w.m106867s(strSubstring)) {
            return "ic_default_file";
        }
        String lowerCase = strSubstring.toLowerCase();
        return (C26117w.m106852d("ppt", lowerCase) || C26117w.m106852d("pptx", lowerCase) || C26117w.m106852d("pptm", lowerCase)) ? "ic_ppt_file" : (C26117w.m106852d("doc", lowerCase) || C26117w.m106852d("docx", lowerCase)) ? "ic_word_file" : (C26117w.m106852d("rar", lowerCase) || C26117w.m106852d("zip", lowerCase)) ? "ic_rar_file" : (C26117w.m106852d("jpg", lowerCase.toLowerCase()) || C26117w.m106852d("png", lowerCase.toLowerCase()) || C26117w.m106852d("jpeg", lowerCase.toLowerCase()) || C26117w.m106852d("psd", lowerCase.toLowerCase()) || C26117w.m106852d("tiff", lowerCase.toLowerCase()) || C26117w.m106852d("gif", lowerCase.toLowerCase()) || C26117w.m106852d("bmp", lowerCase.toLowerCase()) || C26117w.m106852d("heic", lowerCase)) ? "ic_picture_file" : (C26117w.m106852d("mp4", lowerCase.toLowerCase()) || C26117w.m106852d("3gp", lowerCase.toLowerCase()) || C26117w.m106852d("avi", lowerCase.toLowerCase()) || C26117w.m106852d("rmvb", lowerCase.toLowerCase()) || C26117w.m106852d("rm", lowerCase.toLowerCase()) || C26117w.m106852d("asf", lowerCase.toLowerCase()) || C26117w.m106852d("divx", lowerCase.toLowerCase()) || C26117w.m106852d("mpg", lowerCase.toLowerCase()) || C26117w.m106852d("mpeg", lowerCase.toLowerCase()) || C26117w.m106852d("mpe", lowerCase.toLowerCase()) || C26117w.m106852d("mkv", lowerCase.toLowerCase()) || C26117w.m106852d("vob", lowerCase.toLowerCase()) || C26117w.m106852d("flv", lowerCase.toLowerCase()) || C26117w.m106852d("m4v", lowerCase.toLowerCase()) || C26117w.m106852d("mov", lowerCase.toLowerCase()) || C26117w.m106852d("f4v", lowerCase.toLowerCase()) || C26117w.m106852d("wmv", lowerCase.toLowerCase())) ? "ic_video_file" : (C26117w.m106852d("mp3", lowerCase.toLowerCase()) || C26117w.m106852d("wav", lowerCase.toLowerCase()) || C26117w.m106852d("ogg", lowerCase.toLowerCase()) || C26117w.m106852d("amr", lowerCase.toLowerCase()) || C26117w.m106852d("mp3pro", lowerCase.toLowerCase()) || C26117w.m106852d("ra", lowerCase.toLowerCase()) || C26117w.m106852d("rma", lowerCase.toLowerCase()) || C26117w.m106852d("real", lowerCase.toLowerCase()) || C26117w.m106852d("midi", lowerCase.toLowerCase()) || C26117w.m106852d("mid", lowerCase.toLowerCase()) || C26117w.m106852d("mod", lowerCase.toLowerCase()) || C26117w.m106852d("flac", lowerCase.toLowerCase()) || C26117w.m106852d("ape", lowerCase.toLowerCase()) || C26117w.m106852d("aac", lowerCase.toLowerCase()) || C26117w.m106852d("aiff", lowerCase.toLowerCase()) || C26117w.m106852d("m4a", lowerCase.toLowerCase()) || C26117w.m106852d("wav", lowerCase.toLowerCase()) || C26117w.m106852d("wma", lowerCase.toLowerCase())) ? "ic_audio_file" : C26117w.m106852d("pdf", lowerCase) ? "ic_pdf_file" : C26117w.m106852d("epub", lowerCase) ? "ic_epub_file" : (C26117w.m106852d("xlsx", lowerCase) || C26117w.m106852d("xls", lowerCase) || C26117w.m106852d("xlsm", lowerCase) || C26117w.m106852d("xltm", lowerCase) || C26117w.m106852d("xlsb", lowerCase)) ? "ic_excel_file" : C26117w.m106852d("txt", lowerCase) ? "ic_txt_file" : C26117w.m106852d("pdz", lowerCase) ? "ic_pdz_file" : (C26117w.m106852d("que", lowerCase) || C26117w.m106852d("ti", lowerCase)) ? "ic_que_file" : "ic_default_file";
    }

    /* renamed from: M */
    public static boolean m39454M(Attachment attachment) {
        if (attachment != null && attachment.getAtt_clouddisk() != null) {
            AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
            String suffix = att_clouddisk.getSuffix();
            if (C26117w.m106867s(suffix)) {
                String name = att_clouddisk.getName();
                if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                    name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
                }
            }
            if (!C26117w.m106867s(suffix) && m39472c(suffix.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: N */
    public static boolean m39455N(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        return !C26117w.m106867s(suffix) && m39472c(suffix.toLowerCase());
    }

    /* renamed from: O */
    public static boolean m39456O(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        return !C26117w.m106867s(suffix) && m39472c(suffix.toLowerCase());
    }

    /* renamed from: P */
    public static boolean m39457P(File diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String name = diskFile1.getName();
        String strSubstring = name.lastIndexOf(C3734b.f7400h) != -1 ? name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length()) : null;
        return !C26117w.m106867s(strSubstring) && m39472c(strSubstring.toLowerCase());
    }

    /* renamed from: Q */
    public static boolean m39458Q(CloudDiskFile1 file) {
        if (file == null) {
            return false;
        }
        return C26117w.m106852d(CloudDiskFile1.RES_TYPE.COLLECT_CLASS.name(), file.getFiletype()) || C26117w.m106852d(CloudDiskFile1.RES_TYPE.SPEED_CLASS.name(), file.getFiletype());
    }

    /* renamed from: S */
    public static boolean m39460S(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("xlsx", lowerCase) || C26117w.m106852d("xls", lowerCase) || C26117w.m106852d("xlsm", lowerCase) || C26117w.m106852d("xltm", lowerCase) || C26117w.m106852d("xlsb", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: T */
    public static boolean m39461T(CloudDiskFile1 file) {
        if (file == null) {
            return false;
        }
        return file.getShareInfo() != null ? file.getShareInfo().getRw() != null && C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getShareInfo().getOwner()) : Objects.equals(AccountManager.m97946E().m97969F().getPuid(), file.getPuid());
    }

    /* renamed from: U */
    public static boolean m39462U(CloudDiskFile1 file) {
        return (file == null || file.getShareInfo() == null || file.getShareInfo().getRw() == null || C26117w.m106852d(file.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid())) ? false : true;
    }

    /* renamed from: V */
    public static boolean m39463V(CloudDiskFile1 parentFolder, CloudDiskFile1 file) {
        return (file == null || parentFolder.getShareInfo() == null || file.getShareInfo() == null || !Objects.equals(parentFolder.getShareInfo().getType(), file.getShareInfo().getType())) ? false : true;
    }

    /* renamed from: W */
    public static boolean m39464W(CloudDiskFile1 parentFolder, CloudDiskFile1 file) {
        if (parentFolder != null && file != null) {
            if (parentFolder.getShareInfo() != null && file.getShareInfo() != null) {
                return Objects.equals(parentFolder.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid()) && !C26117w.m106852d(parentFolder.getShareInfo().getOwner(), file.getPuid());
            }
            if (!Objects.equals(parentFolder.getPuid(), file.getPuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: X */
    public static boolean m39465X(AttCloudDiskFile attCloudDiskFile) {
        if (attCloudDiskFile == null) {
            return false;
        }
        String suffix = attCloudDiskFile.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = attCloudDiskFile.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("jpg", lowerCase) || C26117w.m106852d("png", lowerCase) || C26117w.m106852d("jpeg", lowerCase) || C26117w.m106852d("gif", lowerCase) || C26117w.m106852d("bmp", lowerCase) || C26117w.m106852d("heic", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Y */
    public static boolean m39466Y(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name)) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("jpg", lowerCase) || C26117w.m106852d("png", lowerCase) || C26117w.m106852d("jpeg", lowerCase) || C26117w.m106852d("gif", lowerCase) || C26117w.m106852d("bmp", lowerCase) || C26117w.m106852d("heic", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Z */
    public static boolean m39467Z(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("jpg", lowerCase.toLowerCase()) || C26117w.m106852d("png", lowerCase.toLowerCase()) || C26117w.m106852d("jpeg", lowerCase.toLowerCase()) || C26117w.m106852d("gif", lowerCase.toLowerCase()) || C26117w.m106852d("bmp", lowerCase.toLowerCase()) || C26117w.m106852d("heic", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39468a(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("mp3", lowerCase) || C26117w.m106852d("m4a", lowerCase) || C26117w.m106852d("m4r", lowerCase) || C26117w.m106852d("amr", lowerCase) || C26117w.m106852d("aac", lowerCase) || C26117w.m106852d("wav", lowerCase) || C26117w.m106852d("flac", lowerCase) || C26117w.m106852d("ape", lowerCase) || C26117w.m106852d("wma", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a0 */
    public static boolean m39469a0(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name)) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        Iterator it = Arrays.asList("pptx", "ppt", "doc", "docx", "xlsx", "xlt", "xlsm", "xls").iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d((String) it.next(), suffix)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b0 */
    public static boolean m39471b0(CloudDiskFile1 file) {
        return (file == null || file.getShareInfo() == null || file.getShareInfo().getRw() == null || C26117w.m106852d(file.getShareInfo().getRw().getResid(), file.getResid())) ? false : true;
    }

    /* renamed from: d0 */
    public static boolean m39475d0(CloudDiskFile1 file) {
        return file != null && Objects.equals(file.getResid(), "-1000");
    }

    /* renamed from: e0 */
    public static boolean m39477e0(CloudDiskFile1 parentFolder, CloudDiskFile1 file) {
        if (file == null) {
            return false;
        }
        return parentFolder == null ? !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getPuid()) : Objects.equals(parentFolder.getObjectId(), "-1") ? !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getPuid()) : parentFolder.getShareInfo() != null ? !C26117w.m106852d(parentFolder.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid()) : C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), parentFolder.getPuid()) || !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getPuid());
    }

    /* renamed from: f0 */
    public static boolean m39479f0(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name)) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("ppt", lowerCase) || C26117w.m106852d("pptx", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g0 */
    public static boolean m39481g0(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("ppt", lowerCase) || C26117w.m106852d("pptx", lowerCase) || C26117w.m106852d("pptm", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h0 */
    public static boolean m39483h0(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        return !C26117w.m106867s(suffix) && C26117w.m106852d("pdf", suffix.toLowerCase());
    }

    /* renamed from: i0 */
    public static boolean m39485i0(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        return !C26117w.m106867s(suffix) && C26117w.m106852d("pdf", suffix.toLowerCase());
    }

    /* renamed from: k */
    public static CloudDiskFile1 m39488k(Resource resource) {
        if (resource == null) {
            return null;
        }
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof YunPan) {
            return m39449H0((YunPan) objM82675A);
        }
        return null;
    }

    /* renamed from: k0 */
    public static boolean m39489k0(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("que", lowerCase) || C26117w.m106852d("ti", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l0 */
    public static boolean m39491l0(CloudDiskFile1 file) {
        if (file == null) {
            return false;
        }
        if (C26117w.m106852d(CloudDiskFile1.RES_TYPE.COLLECT_CLASS.name(), file.getFiletype())) {
            return true;
        }
        C26117w.m106867s(file.getExtinfo());
        return false;
    }

    /* renamed from: m0 */
    public static boolean m39493m0(CloudDiskFile1 file) {
        return file != null && file.getShareInfo() == null;
    }

    /* renamed from: n0 */
    public static boolean m39495n0(CloudDiskFile1 parentFolder, CloudDiskFile1 file) {
        if (file == null) {
            return false;
        }
        return parentFolder == null ? C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getPuid()) : Objects.equals(parentFolder.getObjectId(), "-1") ? C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getPuid()) : parentFolder.getShareInfo() != null ? C26117w.m106852d(parentFolder.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid()) : C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), parentFolder.getPuid()) || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getPuid());
    }

    /* renamed from: o0 */
    public static boolean m39497o0(CloudDiskFile1 file) {
        if (file == null) {
            return false;
        }
        if (file.getShareInfo() != null) {
            return file.getShareInfo().getRw() != null && C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getShareInfo().getOwner());
        }
        return true;
    }

    /* renamed from: p0 */
    public static boolean m39499p0(CloudDiskFile1 file) {
        return file != null && file.getShareInfo() != null && C26117w.m106852d(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), file.getRestype()) && C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), file.getShareInfo().getOwner());
    }

    /* renamed from: q0 */
    public static boolean m39501q0(CloudDiskFile1 file) {
        if (file == null) {
            return false;
        }
        return (file.getShareInfo() == null || !C26117w.m106852d(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), file.getRestype())) ? file.getShareInfo() != null && C26117w.m106852d(CloudDiskFile1.FOLDER_TYPE.SHARE_FOLDER_RW.name(), file.getShareInfo().getType()) : !m39473c0(file);
    }

    /* renamed from: r */
    public static Attachment m39502r(Attachment attachment1) {
        Attachment attachment = null;
        if (attachment1 != null && attachment1.getAtt_video() != null) {
            try {
                AttVideo att_video = attachment1.getAtt_video();
                Attachment attachment2 = new Attachment();
                try {
                    attachment2.setAttachmentType(18);
                    attachment2.setAtt_clouddisk(m39492m(att_video));
                    return attachment2;
                } catch (Exception e11) {
                    e = e11;
                    attachment = attachment2;
                    e.printStackTrace();
                    return attachment;
                }
            } catch (Exception e12) {
                e = e12;
            }
        }
        return attachment;
    }

    /* renamed from: r0 */
    public static boolean m39503r0(CloudDiskFile1 file) {
        return (file == null || file.getShareInfo() == null || !C26117w.m106852d(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), file.getRestype()) || file.getShareInfo().getRw() == null || !C26117w.m106852d(file.getResid(), file.getShareInfo().getRw().getResid())) ? false : true;
    }

    /* renamed from: s */
    public static Attachment m39504s(Attachment attCloud) {
        Attachment attachment = null;
        if (attCloud == null || !m39511v0(attCloud.getAtt_clouddisk())) {
            return null;
        }
        try {
            AttCloudDiskFile att_clouddisk = attCloud.getAtt_clouddisk();
            Attachment attachment2 = new Attachment();
            try {
                attachment2.setAttachmentType(29);
                AttVideo attVideo = new AttVideo();
                attVideo.setCoverUrl(att_clouddisk.getThumbnail());
                attVideo.setCreateTime(System.currentTimeMillis());
                try {
                    attVideo.setFileLength((long) Double.parseDouble(att_clouddisk.getSize()));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                attVideo.setObjectId2(C33960f.m137127c(att_clouddisk.getObjectId()) ? att_clouddisk.getFileId() : att_clouddisk.getObjectId());
                attVideo.setVideoLength(att_clouddisk.getDuration());
                attVideo.setResid(att_clouddisk.getResid());
                attVideo.setObjectId(att_clouddisk.getCrc());
                attVideo.setFileTitle(att_clouddisk.getName());
                attVideo.setIsMirror(att_clouddisk.getIsMirror());
                attVideo.setFid(att_clouddisk.getFid());
                attVideo.setMirrorConfig(att_clouddisk.getMirrorConfig());
                attachment2.setAtt_video(attVideo);
                return attachment2;
            } catch (Exception e12) {
                e = e12;
                attachment = attachment2;
                e.printStackTrace();
                return attachment;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    /* renamed from: t0 */
    public static boolean m39507t0(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name)) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        Iterator it = Arrays.asList("pptx", "ppt", "doc", "docx", "pdf", "xlsx", "xlt", "xlsm", "xls").iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d((String) it.next(), suffix)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u0 */
    public static boolean m39509u0(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        return !C26117w.m106867s(suffix) && C26117w.m106852d("txt", suffix.toLowerCase());
    }

    /* renamed from: v0 */
    public static boolean m39511v0(AttCloudDiskFile diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("mp4", lowerCase) || C26117w.m106852d("3gp", lowerCase) || C26117w.m106852d("avi", lowerCase) || C26117w.m106852d("rmvb", lowerCase) || C26117w.m106852d("rm", lowerCase) || C26117w.m106852d("asf", lowerCase) || C26117w.m106852d("divx", lowerCase) || C26117w.m106852d("mpg", lowerCase) || C26117w.m106852d("mpeg", lowerCase) || C26117w.m106852d("mpe", lowerCase) || C26117w.m106852d("mkv", lowerCase) || C26117w.m106852d("vob", lowerCase) || C26117w.m106852d("flv", lowerCase) || C26117w.m106852d("m4v", lowerCase) || C26117w.m106852d("mov", lowerCase) || C26117w.m106852d("f4v", lowerCase) || C26117w.m106852d("wmv", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: w0 */
    public static boolean m39513w0(CloudDiskFile1 diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("mp4", lowerCase) || C26117w.m106852d("3gp", lowerCase) || C26117w.m106852d("avi", lowerCase) || C26117w.m106852d("rmvb", lowerCase) || C26117w.m106852d("rm", lowerCase) || C26117w.m106852d("asf", lowerCase) || C26117w.m106852d("divx", lowerCase) || C26117w.m106852d("mpg", lowerCase) || C26117w.m106852d("mpeg", lowerCase) || C26117w.m106852d("mpe", lowerCase) || C26117w.m106852d("mkv", lowerCase) || C26117w.m106852d("vob", lowerCase) || C26117w.m106852d("flv", lowerCase) || C26117w.m106852d("m4v", lowerCase) || C26117w.m106852d("mov", lowerCase) || C26117w.m106852d("f4v", lowerCase) || C26117w.m106852d("wmv", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x0 */
    public static boolean m39515x0(YunPan diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String suffix = diskFile1.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = diskFile1.getName();
            if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
        }
        if (!C26117w.m106867s(suffix)) {
            String lowerCase = suffix.toLowerCase();
            if (C26117w.m106852d("mp4", lowerCase) || C26117w.m106852d("3gp", lowerCase) || C26117w.m106852d("avi", lowerCase) || C26117w.m106852d("rmvb", lowerCase) || C26117w.m106852d("rm", lowerCase) || C26117w.m106852d("asf", lowerCase) || C26117w.m106852d("divx", lowerCase) || C26117w.m106852d("mpg", lowerCase) || C26117w.m106852d("mpeg", lowerCase) || C26117w.m106852d("mpe", lowerCase) || C26117w.m106852d("mkv", lowerCase) || C26117w.m106852d("vob", lowerCase) || C26117w.m106852d("flv", lowerCase) || C26117w.m106852d("m4v", lowerCase) || C26117w.m106852d("mov", lowerCase) || C26117w.m106852d("f4v", lowerCase) || C26117w.m106852d("wmv", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y */
    public static String m39516y(long startTime, long endTime) {
        long j11 = endTime - startTime;
        long j12 = j11 / 86400000;
        long j13 = j11 % 86400000;
        long j14 = j13 / 3600000;
        long j15 = (j13 % 3600000) / 60000;
        if (j12 > 0) {
            return j12 + "天";
        }
        if (j14 > 0) {
            return j14 + "小时";
        }
        if (j15 <= 0) {
            return "";
        }
        return j15 + "分钟";
    }

    /* renamed from: y0 */
    public static boolean m39517y0(File diskFile1) {
        if (diskFile1 == null) {
            return false;
        }
        String name = diskFile1.getName();
        String strSubstring = name.lastIndexOf(C3734b.f7400h) != -1 ? name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length()) : null;
        if (!C26117w.m106867s(strSubstring)) {
            String lowerCase = strSubstring.toLowerCase();
            if (C26117w.m106852d("mp4", lowerCase) || C26117w.m106852d("3gp", lowerCase) || C26117w.m106852d("avi", lowerCase) || C26117w.m106852d("rmvb", lowerCase) || C26117w.m106852d("rm", lowerCase) || C26117w.m106852d("asf", lowerCase) || C26117w.m106852d("divx", lowerCase) || C26117w.m106852d("mpg", lowerCase) || C26117w.m106852d("mpeg", lowerCase) || C26117w.m106852d("mpe", lowerCase) || C26117w.m106852d("mkv", lowerCase) || C26117w.m106852d("vob", lowerCase) || C26117w.m106852d("flv", lowerCase) || C26117w.m106852d("m4v", lowerCase) || C26117w.m106852d("mov", lowerCase) || C26117w.m106852d("f4v", lowerCase) || C26117w.m106852d("wmv", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public static String m39436B(String extInfo) {
        try {
            return new JSONObject(extInfo).optString("data");
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: C0 */
    public static void m39439C0(final Context context, CloudDiskFile1 diskFile, String path, String fileType, YunPanAnalysis yunPanAnalysis) {
        File file = new File(path);
        if (!file.exists()) {
            C6518a.m23606k(context, "文件路径不存在").m23623s();
            return;
        }
        String strM41368e = C10849w.m41368e(file.getAbsolutePath());
        if (fileType == null || C26117w.m106865q(strM41368e)) {
            C6518a.m23606k(context, "不支持打开的文件格式").m23623s();
            return;
        }
        if (C26117w.m106852d(strM41368e, C10849w.m41372i(strM41368e))) {
            Intent intent = new Intent(context, (Class<?>) AttachmentVideoActivity.class);
            intent.putExtra("videoAttachment", m39482h(diskFile));
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        if (C26117w.m106852d(strM41368e, C10849w.m41366c(strM41368e))) {
            Intent intent2 = new Intent(context, (Class<?>) SsvideoPlayerActivity.class);
            intent2.setData(Uri.fromFile(file));
            intent2.setAction("android.intent.action.VIEW");
            if (!Activity.class.isInstance(context)) {
                intent2.addFlags(268435456);
            }
            context.startActivity(intent2);
            return;
        }
        if (C26117w.m106852d(strM41368e, C10849w.m41370g(strM41368e))) {
            ArrayList arrayList = new ArrayList();
            Uri.fromFile(file).getPath();
            arrayList.add(Uri.fromFile(file).getPath());
            TopicImageViewerActivity.m60132C5(context, arrayList, 0);
            return;
        }
        if (!C26117w.m106852d(strM41368e, C10849w.m41367d(strM41368e))) {
            m39470b(context, file, strM41368e);
            return;
        }
        if (!C26117w.m106853e(fileType, "epub") && !C26117w.m106853e(fileType, "txt") && !C26117w.m106853e(fileType, "pdzx") && !C26117w.m106853e(fileType, "pdz") && !C26117w.m106853e(fileType, "pdg")) {
            m39470b(context, file, strM41368e);
            return;
        }
        Book book = new Book();
        book.setBookPath(path);
        if (yunPanAnalysis != null) {
            book.setSsid(yunPanAnalysis.getObjectId());
            book.statisticFrom = yunPanAnalysis.getBookFrom();
            book.statisticExt = yunPanAnalysis.getExt();
        }
        if (diskFile != null) {
            book.setBook_source(14);
            book.setExtras(C0133a.m642g(diskFile));
        }
        CBook cBookM134733n = C33161u.m134733n(context, book, file);
        if (cBookM134733n != null) {
            Intent openBookIntent = CReader.getOpenBookIntent(context, cBookM134733n);
            if (!Activity.class.isInstance(context)) {
                openBookIntent.addFlags(268435456);
            }
            context.startActivity(openBookIntent);
        }
    }

    /* renamed from: G0 */
    public static List<String> m39447G0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("mp4");
        arrayList.add("3gp");
        arrayList.add("avi");
        arrayList.add("rmvb");
        arrayList.add("rm");
        arrayList.add("asf");
        arrayList.add("divx");
        arrayList.add("mpg");
        arrayList.add("mpeg");
        arrayList.add("mpe");
        arrayList.add("mkv");
        arrayList.add("vob");
        arrayList.add("flv");
        arrayList.add("m4v");
        arrayList.add("mov");
        arrayList.add("f4v");
        arrayList.add("wmv");
        return arrayList;
    }

    /* renamed from: H0 */
    public static CloudDiskFile1 m39449H0(YunPan yunPan) {
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        try {
            cloudDiskFile1.setName(yunPan.getName());
            cloudDiskFile1.setIsfile(yunPan.isfile());
            cloudDiskFile1.setSize(yunPan.getSize());
            String id2 = yunPan.getId();
            if (C26117w.m106865q(id2)) {
                id2 = yunPan.getObjectId();
            }
            cloudDiskFile1.setObjectId(id2);
            cloudDiskFile1.setPuid(yunPan.getPuid());
            cloudDiskFile1.setResid(yunPan.getResid());
            cloudDiskFile1.setCrc(yunPan.getCrc());
            String suffix = "";
            if (C26117w.m106865q(yunPan.getSuffix())) {
                String name = yunPan.getName();
                if (name.lastIndexOf(C3734b.f7400h) != -1) {
                    suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
                }
            } else {
                suffix = yunPan.getSuffix();
            }
            cloudDiskFile1.setSuffix(suffix);
            cloudDiskFile1.setDownUrl(yunPan.getDownPath());
            cloudDiskFile1.setThumbnail(yunPan.getThumbnail());
            cloudDiskFile1.setPreview(yunPan.getPreview());
            String parentPath = yunPan.getParentPath();
            if (!C26117w.m106865q(yunPan.getId())) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", yunPan.getId());
                if (C26117w.m106865q(parentPath) || !parentPath.contains("objectId")) {
                    parentPath = jSONObject.toString();
                }
            }
            cloudDiskFile1.setParentPath(parentPath);
            cloudDiskFile1.setExtinfo(yunPan.getExtinfo());
            cloudDiskFile1.setIsMirror(yunPan.getIsMirror());
            cloudDiskFile1.setFid(yunPan.getFid());
            cloudDiskFile1.setMirrorConfig(yunPan.getMirrorConfig());
            cloudDiskFile1.setShareInfo(yunPan.getShareInfo());
            cloudDiskFile1.setRestype(yunPan.getRestype());
            cloudDiskFile1.setRestypevalue(yunPan.getRestypevalue());
            cloudDiskFile1.setForbidDownload(yunPan.getForbidDownload());
            return cloudDiskFile1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudDiskFile1;
        }
    }

    /* renamed from: J */
    public static Intent m39451J(Context context, File appFile) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(65);
        }
        intent.setDataAndType(FileProvider.getUriForFile(context, C0112b.m560a() + ".appFileProvider", appFile), "application/vnd.android.package-archive");
        return intent;
    }

    /* renamed from: b */
    public static void m39470b(Context context, File f11, String mimeType) {
        try {
            Uri uriForFile = FileProvider.getUriForFile(context, C0112b.m560a() + ".appFileProvider", f11);
            if (Objects.equals(C10849w.f36634g[0], mimeType)) {
                Intent intentM39451J = m39451J(context, f11);
                if (context.getPackageManager().queryIntentActivities(intentM39451J, 0).size() <= 0) {
                    C6518a.m23606k(context, "沒有支持打开该应用的软件").m23623s();
                    return;
                } else if (context instanceof Activity) {
                    ((Activity) context).startActivityForResult(intentM39451J, 3000);
                    return;
                } else {
                    intentM39451J.addFlags(268435456);
                    context.startActivity(intentM39451J);
                    return;
                }
            }
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setAction("android.intent.action.VIEW");
            intent.addFlags(1);
            intent.setDataAndType(uriForFile, mimeType);
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    if (resolveInfo.activityInfo.packageName.contains("com.chaoxing")) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        arrayList.add(new ComponentName(activityInfo.packageName, activityInfo.name));
                    }
                }
                Intent intentCreateChooser = Intent.createChooser(intent, "立即打开");
                if (Build.VERSION.SDK_INT >= 24) {
                    intentCreateChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", (Parcelable[]) arrayList.toArray(new ComponentName[0]));
                }
                if (!Activity.class.isInstance(context)) {
                    intentCreateChooser.addFlags(268435456);
                }
                context.startActivity(intentCreateChooser);
                return;
            }
            C6518a.m23606k(context, "沒有支持打开该应用的软件").m23623s();
        } catch (Exception e11) {
            e11.printStackTrace();
            C6518a.m23606k(context, "沒有支持打开该应用的软件").m23623s();
        }
    }

    /* renamed from: c */
    public static boolean m39472c(String suffix) {
        return C26117w.m106852d("mp3", suffix) || C26117w.m106852d("wav", suffix) || C26117w.m106852d("ogg", suffix) || C26117w.m106852d("amr", suffix) || C26117w.m106852d("mp3pro", suffix) || C26117w.m106852d("ra", suffix) || C26117w.m106852d("rma", suffix) || C26117w.m106852d("real", suffix) || C26117w.m106852d("midi", suffix) || C26117w.m106852d("mid", suffix) || C26117w.m106852d("mod", suffix) || C26117w.m106852d("flac", suffix) || C26117w.m106852d("ape", suffix) || C26117w.m106852d("aac", suffix) || C26117w.m106852d("aiff", suffix) || C26117w.m106852d("m4a", suffix) || C26117w.m106852d("wav", suffix) || C26117w.m106852d("wma", suffix);
    }

    /* renamed from: c0 */
    public static boolean m39473c0(CloudDiskFile1 folder) {
        return folder != null && C26117w.m106852d("-1000", folder.getResid());
    }

    /* renamed from: d */
    public static CloudDiskFile1 m39474d(DownCloudData dbData) {
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        cloudDiskFile1.setResid(dbData.getResId());
        cloudDiskFile1.setSize(dbData.getTotalSize() + "");
        cloudDiskFile1.setObjectId(dbData.getObjectId());
        cloudDiskFile1.setIsfile(true);
        if (dbData.getName() == null || !dbData.getName().contains(".temp")) {
            cloudDiskFile1.setName(dbData.getName());
            return cloudDiskFile1;
        }
        cloudDiskFile1.setName(dbData.getName().substring(0, dbData.getName().length() - 5));
        return cloudDiskFile1;
    }

    /* renamed from: e */
    public static YunPan m39476e(AttCloudDiskFile cloudDiskFile) {
        YunPan yunPan = new YunPan();
        yunPan.setParentPath(cloudDiskFile.getParentPath());
        yunPan.setName(cloudDiskFile.getName());
        yunPan.setId(cloudDiskFile.getObjectId());
        yunPan.setPuid(cloudDiskFile.getPuid());
        String name = cloudDiskFile.getName();
        yunPan.setResid(cloudDiskFile.getResid());
        yunPan.setObjectId(cloudDiskFile.getObjectId());
        String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        if (C26117w.m106867s(cloudDiskFile.getSuffix())) {
            yunPan.setSuffix(strSubstring);
        } else {
            yunPan.setSuffix(cloudDiskFile.getSuffix());
        }
        yunPan.setCrc(cloudDiskFile.getCrc());
        yunPan.setSize(cloudDiskFile.getSize());
        yunPan.setIsfile(cloudDiskFile.isfile());
        yunPan.setThumbnail(cloudDiskFile.getThumbnail());
        yunPan.setPreview(cloudDiskFile.getPreview());
        yunPan.setExtinfo(cloudDiskFile.getExtinfo());
        yunPan.setDuration(cloudDiskFile.getDuration());
        yunPan.setIsMirror(cloudDiskFile.getIsMirror());
        yunPan.setFid(cloudDiskFile.getFid());
        yunPan.setMirrorConfig(cloudDiskFile.getMirrorConfig());
        return yunPan;
    }

    /* renamed from: f */
    public static YunPan m39478f(CloudDiskFile1 cloudDiskFile) {
        YunPan yunPan = new YunPan();
        yunPan.setParentPath(cloudDiskFile.getParentPath());
        yunPan.setFiletype(cloudDiskFile.getFiletype());
        yunPan.setFilepath(cloudDiskFile.getFilepath());
        yunPan.setName(cloudDiskFile.getName());
        yunPan.setId(cloudDiskFile.getObjectId());
        yunPan.setPuid(cloudDiskFile.getPuid());
        String name = cloudDiskFile.getName();
        yunPan.setResid(cloudDiskFile.getResid());
        yunPan.setObjectId(cloudDiskFile.getObjectId());
        String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        if (C26117w.m106867s(cloudDiskFile.getSuffix())) {
            yunPan.setSuffix(strSubstring);
        } else {
            yunPan.setSuffix(cloudDiskFile.getSuffix());
        }
        yunPan.setCrc(cloudDiskFile.getCrc());
        yunPan.setSize(cloudDiskFile.getSize());
        yunPan.setIsfile(cloudDiskFile.isIsfile());
        yunPan.setThumbnail(cloudDiskFile.getThumbnail());
        yunPan.setPreview(cloudDiskFile.getPreview());
        yunPan.setExtinfo(cloudDiskFile.getExtinfo());
        yunPan.setDuration(cloudDiskFile.getDuration());
        yunPan.setIsMirror(cloudDiskFile.getIsMirror());
        yunPan.setFid(cloudDiskFile.getFid());
        yunPan.setMirrorConfig(cloudDiskFile.getMirrorConfig());
        yunPan.setShareInfo(cloudDiskFile.getShareInfo());
        yunPan.setRestype(cloudDiskFile.getRestype());
        yunPan.setRestypevalue(cloudDiskFile.getRestypevalue());
        return yunPan;
    }

    /* renamed from: g */
    public static ArrayList<CloudDiskFile1> m39480g(String value, Account account) {
        ArrayList<CloudDiskFile1> arrayList = new ArrayList<>();
        if (C26117w.m106865q(value)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("typeflag");
            if (!C26117w.m106865q(strOptString)) {
                int i11 = 0;
                if (C23252g.f85759l.equals(strOptString) || C23252g.f85763p.equals(strOptString)) {
                    JSONArray jSONArray = new JSONArray(jSONObject.optString(C39569b.a.f143600m));
                    while (i11 < jSONArray.length()) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONArray.optJSONObject(i11).toString(), CloudDiskFile1.class);
                        if (!C26117w.m106865q(cloudDiskFile1.getObjectId())) {
                            String parentPath = cloudDiskFile1.getParentPath();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
                            if (C26117w.m106865q(parentPath) || !parentPath.contains("objectId")) {
                                cloudDiskFile1.setParentPath(jSONObject2.toString());
                            }
                        }
                        cloudDiskFile1.setPuid(account.getPuid());
                        arrayList.add(cloudDiskFile1);
                        i11++;
                    }
                } else if (C23252g.f85764q.equals(strOptString)) {
                    JSONArray jSONArray2 = new JSONArray(jSONObject.optString(C39569b.a.f143600m));
                    while (i11 < jSONArray2.length()) {
                        CloudDiskFile1 cloudDiskFile1M39488k = m39488k((Resource) C41243d.m166798a().m107935r(jSONArray2.optJSONObject(i11).toString(), Resource.class));
                        if (cloudDiskFile1M39488k != null) {
                            if (!C26117w.m106865q(cloudDiskFile1M39488k.getObjectId())) {
                                String parentPath2 = cloudDiskFile1M39488k.getParentPath();
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("objectId", cloudDiskFile1M39488k.getObjectId());
                                if (C26117w.m106865q(parentPath2) || !parentPath2.contains("objectId")) {
                                    cloudDiskFile1M39488k.setParentPath(jSONObject3.toString());
                                }
                            }
                            cloudDiskFile1M39488k.setPuid(account.getPuid());
                            arrayList.add(cloudDiskFile1M39488k);
                        }
                        i11++;
                    }
                }
                return arrayList;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: i */
    public static List<Attachment> m39484i(List<CloudDiskFile1> selectedCloudList) {
        ArrayList arrayList = new ArrayList();
        Iterator<CloudDiskFile1> it = selectedCloudList.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51851l(it.next()));
        }
        return arrayList;
    }

    /* renamed from: j */
    public static Resource m39486j(CloudDiskFile1 cloudDiskFile) {
        if (cloudDiskFile == null) {
            return null;
        }
        Resource resource = new Resource();
        resource.setCataid("100000036");
        resource.setCataName("云盘文件夹");
        YunPan yunPanM39478f = m39478f(cloudDiskFile);
        resource.setContent(C0133a.m642g(yunPanM39478f));
        resource.setId(yunPanM39478f.isfile() ? yunPanM39478f.getId() : yunPanM39478f.getResid());
        resource.setKey(yunPanM39478f.isfile() ? yunPanM39478f.getId() : yunPanM39478f.getResid());
        resource.setOwner(AccountManager.m97946E().m97969F().getUid());
        resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
        return resource;
    }

    /* renamed from: l */
    public static AttCloudDiskFile m39490l(File file, String path, Account account) {
        if (file == null) {
            return new AttCloudDiskFile();
        }
        AttCloudDiskFile attCloudDiskFile = new AttCloudDiskFile();
        attCloudDiskFile.setName(file.getName());
        attCloudDiskFile.setPuid(account.getPuid());
        attCloudDiskFile.setParentPath(path + "/" + file.getName());
        attCloudDiskFile.setAuthor(account.getName());
        attCloudDiskFile.setSize(String.valueOf(file.length()));
        attCloudDiskFile.setFileSize(C10849w.m41364a((double) file.length()));
        attCloudDiskFile.setIsfile(true);
        String name = file.getName();
        attCloudDiskFile.setSuffix(name.substring(name.lastIndexOf(C3734b.f7400h) + 1));
        attCloudDiskFile.setUid(account.getUid());
        return attCloudDiskFile;
    }

    @NonNull
    /* renamed from: m */
    public static AttCloudDiskFile m39492m(AttVideo attVideo) {
        AttCloudDiskFile attCloudDiskFile = new AttCloudDiskFile();
        attCloudDiskFile.setObjectId(attVideo.getObjectId2());
        attCloudDiskFile.setThumbnail(attVideo.getCoverUrl());
        attCloudDiskFile.setDuration(attVideo.getVideoLength());
        attCloudDiskFile.setResid(attVideo.getResid());
        attCloudDiskFile.setCrc(attVideo.getObjectId());
        attCloudDiskFile.setName(attVideo.getFileTitle());
        attCloudDiskFile.setIsMirror(attVideo.getIsMirror());
        attCloudDiskFile.setFid(attVideo.getFid());
        attCloudDiskFile.setMirrorConfig(attVideo.getMirrorConfig());
        attCloudDiskFile.setSize(attVideo.getFileLength() + "");
        attCloudDiskFile.setIsfile(true);
        return attCloudDiskFile;
    }

    /* renamed from: n */
    public static CloudDiskFile1 m39494n(UriFile file, String rawData, Account account) {
        CloudDiskFile1 cloudDiskFile1 = null;
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            String strOptString = jSONObject.optString("objectId");
            CloudDiskFile1 cloudDiskFile12 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
            if (cloudDiskFile12 == null) {
                cloudDiskFile12 = new CloudDiskFile1();
                try {
                    cloudDiskFile12.setObjectId(strOptString);
                } catch (Exception e11) {
                    e = e11;
                    cloudDiskFile1 = cloudDiskFile12;
                    e.printStackTrace();
                    return cloudDiskFile1;
                }
            }
            cloudDiskFile1 = cloudDiskFile12;
            cloudDiskFile1.setName(file.getName());
            if (!C26117w.m106865q(strOptString)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("objectId", strOptString);
                cloudDiskFile1.setParentPath(jSONObject2.toString());
            }
            cloudDiskFile1.setIsfile(true);
            cloudDiskFile1.setPuid(account.getPuid());
            String name = file.getName();
            cloudDiskFile1.setSuffix(name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length()));
            cloudDiskFile1.setSize(file.length() + "");
            return cloudDiskFile1;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: o */
    public static CloudDiskFile1 m39496o(ImportFileInfo file, String rawData, Account account) {
        CloudDiskFile1 cloudDiskFile1 = null;
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            String strOptString = jSONObject.optString("objectId");
            CloudDiskFile1 cloudDiskFile12 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
            if (cloudDiskFile12 == null) {
                cloudDiskFile12 = new CloudDiskFile1();
                try {
                    cloudDiskFile12.setObjectId(strOptString);
                } catch (Exception e11) {
                    e = e11;
                    cloudDiskFile1 = cloudDiskFile12;
                    e.printStackTrace();
                    return cloudDiskFile1;
                }
            }
            cloudDiskFile1 = cloudDiskFile12;
            cloudDiskFile1.setName(file.getName());
            if (!C26117w.m106865q(strOptString)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("objectId", strOptString);
                cloudDiskFile1.setParentPath(jSONObject2.toString());
            }
            cloudDiskFile1.setIsfile(true);
            cloudDiskFile1.setPuid(account.getPuid());
            String name = file.getName();
            cloudDiskFile1.setSuffix(name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length()));
            cloudDiskFile1.setSize(file.length() + "");
            return cloudDiskFile1;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: p */
    public static List<CloudDiskFile1> m39498p(List<Attachment> selectedCloudList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Attachment> it = selectedCloudList.iterator();
        while (it.hasNext()) {
            arrayList.add(m39518z(it.next()));
        }
        return arrayList;
    }

    /* renamed from: q */
    public static Resource m39500q(CloudDiskFile1 cloudDiskFile, Account account) {
        if (cloudDiskFile == null) {
            return null;
        }
        Resource resource = new Resource();
        resource.setCataid("100000019");
        resource.setCataName("云盘");
        YunPan yunPanM39478f = m39478f(cloudDiskFile);
        resource.setContent(C41243d.m166798a().m107913D(yunPanM39478f));
        resource.setId(yunPanM39478f.getId());
        resource.setKey(yunPanM39478f.getId());
        resource.setOwner(account.getUid());
        resource.setUnitId(account.getFid());
        return resource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public static ArrayList<Attachment> m39508u(List<Attachment> lists) {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        try {
            arrayList.addAll(lists);
            if (!arrayList.isEmpty()) {
                HashMap map = new HashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Attachment attachment = (Attachment) it.next();
                    if (attachment.getAtt_clouddisk() != null && m39511v0(attachment.getAtt_clouddisk())) {
                        int iIndexOf = arrayList.indexOf(attachment);
                        map.put(Integer.valueOf(iIndexOf), m39504s(attachment));
                        it.remove();
                    }
                }
                for (Integer num : map.keySet()) {
                    arrayList.add(num.intValue(), map.get(num));
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m39514x(File file) throws IOException {
        String strM39293b;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            strM39293b = C10295a.m39293b(fileInputStream);
            try {
                fileInputStream.close();
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                if (!C26117w.m106865q(strM39293b)) {
                }
            }
        } catch (Exception e12) {
            e = e12;
            strM39293b = "";
        }
        return !C26117w.m106865q(strM39293b) ? "" : strM39293b;
    }

    /* renamed from: z */
    public static CloudDiskFile1 m39518z(Attachment attachment) {
        if (attachment == null) {
            return null;
        }
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        try {
            AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
            cloudDiskFile1.setSize(att_clouddisk.getSize());
            cloudDiskFile1.setName(att_clouddisk.getName());
            cloudDiskFile1.setIsfile(att_clouddisk.isfile());
            String fileId = att_clouddisk.getFileId();
            if (C26117w.m106865q(fileId)) {
                fileId = att_clouddisk.getObjectId();
            }
            cloudDiskFile1.setObjectId(fileId);
            String parentPath = att_clouddisk.getParentPath();
            if (!C26117w.m106865q(cloudDiskFile1.getObjectId())) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", cloudDiskFile1.getObjectId());
                if (C26117w.m106865q(parentPath) || !parentPath.contains("objectId")) {
                    parentPath = jSONObject.toString();
                }
            }
            cloudDiskFile1.setParentPath(parentPath);
            cloudDiskFile1.setPuid(att_clouddisk.getPuid());
            cloudDiskFile1.setResid(att_clouddisk.getResid());
            cloudDiskFile1.setCrc(att_clouddisk.getCrc());
            cloudDiskFile1.setDownUrl(att_clouddisk.getDownPath());
            cloudDiskFile1.setPreview(att_clouddisk.getPreview());
            cloudDiskFile1.setThumbnail(att_clouddisk.getThumbnail());
            String suffix = "";
            if (C26117w.m106865q(att_clouddisk.getSuffix())) {
                String name = att_clouddisk.getName();
                if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                    suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
                }
            } else {
                suffix = att_clouddisk.getSuffix();
            }
            cloudDiskFile1.setSuffix(suffix);
            cloudDiskFile1.setExtinfo(att_clouddisk.getExtinfo());
            cloudDiskFile1.setIsMirror(att_clouddisk.getIsMirror());
            cloudDiskFile1.setFid(att_clouddisk.getFid());
            cloudDiskFile1.setMirrorConfig(att_clouddisk.getMirrorConfig());
            cloudDiskFile1.setForbidDownload(att_clouddisk.getForbidDownload());
            return cloudDiskFile1;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return cloudDiskFile1;
        }
    }

    /* renamed from: A */
    public static String m39434A(String thumbnail, int width, int height, int quality) {
        if (C26117w.m106865q(thumbnail)) {
            return null;
        }
        if (thumbnail.contains("origin")) {
            return thumbnail.replaceFirst("origin", width + "," + height + "," + quality);
        }
        return thumbnail;
    }

    /* renamed from: E */
    public static int m39442E(Context context, CloudDiskFile1 diskFile1) {
        if (!C26117w.m106852d(diskFile1.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name()) && !C26117w.m106852d(diskFile1.getFiletype(), CloudDiskFile1.RES_TYPE.COLLECT_CLASS.name())) {
            String suffix = diskFile1.getSuffix();
            if (C26117w.m106867s(suffix)) {
                String name = diskFile1.getName();
                if (!C26117w.m106867s(name)) {
                    name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
                }
            }
            if (!C26117w.m106867s(suffix)) {
                String lowerCase = suffix.toLowerCase();
                if (!C26117w.m106852d("ppt", lowerCase) && !C26117w.m106852d("pptx", lowerCase) && !C26117w.m106852d("pptm", lowerCase)) {
                    if (!C26117w.m106852d("doc", lowerCase) && !C26117w.m106852d("docx", lowerCase)) {
                        if (!C26117w.m106852d("rar", lowerCase) && !C26117w.m106852d("zip", lowerCase)) {
                            if (!C26117w.m106852d("jpg", lowerCase) && !C26117w.m106852d("png", lowerCase) && !C26117w.m106852d("jpeg", lowerCase) && !C26117w.m106852d("psd", lowerCase) && !C26117w.m106852d("tiff", lowerCase) && !C26117w.m106852d("gif", lowerCase) && !C26117w.m106852d("bmp", lowerCase) && !C26117w.m106852d("heic", lowerCase)) {
                                if (!C26117w.m106852d("mp4", lowerCase) && !C26117w.m106852d("3gp", lowerCase) && !C26117w.m106852d("avi", lowerCase) && !C26117w.m106852d("rmvb", lowerCase) && !C26117w.m106852d("rm", lowerCase) && !C26117w.m106852d("asf", lowerCase) && !C26117w.m106852d("divx", lowerCase) && !C26117w.m106852d("mpg", lowerCase) && !C26117w.m106852d("mpeg", lowerCase) && !C26117w.m106852d("mpe", lowerCase) && !C26117w.m106852d("mkv", lowerCase) && !C26117w.m106852d("vob", lowerCase) && !C26117w.m106852d("flv", lowerCase) && !C26117w.m106852d("m4v", lowerCase) && !C26117w.m106852d("mov", lowerCase) && !C26117w.m106852d("f4v", lowerCase) && !C26117w.m106852d("wmv", lowerCase)) {
                                    if (!C26117w.m106852d("mp3", lowerCase) && !C26117w.m106852d("wav", lowerCase) && !C26117w.m106852d("ogg", lowerCase) && !C26117w.m106852d("amr", lowerCase) && !C26117w.m106852d("mp3pro", lowerCase) && !C26117w.m106852d("ra", lowerCase) && !C26117w.m106852d("rma", lowerCase) && !C26117w.m106852d("real", lowerCase) && !C26117w.m106852d("midi", lowerCase) && !C26117w.m106852d("mid", lowerCase) && !C26117w.m106852d("mod", lowerCase) && !C26117w.m106852d("flac", lowerCase) && !C26117w.m106852d("ape", lowerCase) && !C26117w.m106852d("aac", lowerCase) && !C26117w.m106852d("aiff", lowerCase) && !C26117w.m106852d("m4a", lowerCase) && !C26117w.m106852d("wav", lowerCase) && !C26117w.m106852d("wma", lowerCase)) {
                                        if (C26117w.m106852d("pdf", lowerCase)) {
                                            return C8207R.drawable.ic_pdf_file;
                                        }
                                        if (C26117w.m106852d("epub", lowerCase)) {
                                            return C8207R.drawable.ic_epub_file;
                                        }
                                        if (!C26117w.m106852d("xlsx", lowerCase) && !C26117w.m106852d("xls", lowerCase) && !C26117w.m106852d("xlsm", lowerCase) && !C26117w.m106852d("xltm", lowerCase) && !C26117w.m106852d("xlsb", lowerCase)) {
                                            if (C26117w.m106852d("txt", lowerCase)) {
                                                return C8207R.drawable.ic_txt_file;
                                            }
                                            if (C26117w.m106852d("pdz", lowerCase)) {
                                                return C8207R.drawable.ic_pdz_file;
                                            }
                                            if (!C26117w.m106852d("que", lowerCase) && !C26117w.m106852d("ti", lowerCase)) {
                                                return C8207R.drawable.ic_default_file;
                                            }
                                            return C8207R.drawable.ic_que_file;
                                        }
                                        return C8207R.drawable.ic_excel_file;
                                    }
                                    return C8207R.drawable.ic_audio_file;
                                }
                                return C8207R.drawable.ic_video_file;
                            }
                            return C8207R.drawable.ic_picture_file;
                        }
                        return C8207R.drawable.ic_rar_file;
                    }
                    return C8207R.drawable.ic_word_file;
                }
                return C8207R.drawable.ic_ppt_file;
            }
            return C8207R.drawable.ic_default_file;
        }
        return C8207R.drawable.ic_res_micro_course;
    }

    /* renamed from: F0 */
    public static boolean m39445F0(CloudDiskFile1 file) {
        return Objects.equals(AccountManager.m97946E().m97969F().getPuid(), file.getPuid());
    }

    /* renamed from: G */
    public static int m39446G(Context context, File file) {
        String name = file.getName();
        String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        if (!C26117w.m106867s(strSubstring)) {
            String lowerCase = strSubstring.toLowerCase();
            if (!C26117w.m106852d("ppt", lowerCase) && !C26117w.m106852d("pptx", lowerCase) && !C26117w.m106852d("pptm", lowerCase)) {
                if (!C26117w.m106852d("doc", lowerCase) && !C26117w.m106852d("docx", lowerCase)) {
                    if (!C26117w.m106852d("rar", lowerCase) && !C26117w.m106852d("zip", lowerCase)) {
                        if (!C26117w.m106852d("jpg", lowerCase) && !C26117w.m106852d("png", lowerCase) && !C26117w.m106852d("jpeg", lowerCase) && !C26117w.m106852d("psd", lowerCase) && !C26117w.m106852d("tiff", lowerCase) && !C26117w.m106852d("gif", lowerCase) && !C26117w.m106852d("bmp", lowerCase)) {
                            if (!C26117w.m106852d("mp4", lowerCase) && !C26117w.m106852d("3gp", lowerCase) && !C26117w.m106852d("avi", lowerCase) && !C26117w.m106852d("rmvb", lowerCase) && !C26117w.m106852d("rm", lowerCase) && !C26117w.m106852d("asf", lowerCase) && !C26117w.m106852d("divx", lowerCase) && !C26117w.m106852d("mpg", lowerCase) && !C26117w.m106852d("mpeg", lowerCase) && !C26117w.m106852d("mpe", lowerCase) && !C26117w.m106852d("mkv", lowerCase) && !C26117w.m106852d("vob", lowerCase) && !C26117w.m106852d("flv", lowerCase) && !C26117w.m106852d("m4v", lowerCase) && !C26117w.m106852d("mov", lowerCase) && !C26117w.m106852d("f4v", lowerCase) && !C26117w.m106852d("wmv", lowerCase)) {
                                if (!C26117w.m106852d("mp3", lowerCase) && !C26117w.m106852d("wav", lowerCase) && !C26117w.m106852d("ogg", lowerCase) && !C26117w.m106852d("amr", lowerCase) && !C26117w.m106852d("mp3pro", lowerCase) && !C26117w.m106852d("ra", lowerCase) && !C26117w.m106852d("rma", lowerCase) && !C26117w.m106852d("real", lowerCase) && !C26117w.m106852d("midi", lowerCase) && !C26117w.m106852d("mid", lowerCase) && !C26117w.m106852d("mod", lowerCase) && !C26117w.m106852d("flac", lowerCase) && !C26117w.m106852d("ape", lowerCase) && !C26117w.m106852d("aac", lowerCase) && !C26117w.m106852d("aiff", lowerCase) && !C26117w.m106852d("m4a", lowerCase) && !C26117w.m106852d("wav", lowerCase) && !C26117w.m106852d("wma", lowerCase)) {
                                    if (C26117w.m106852d("pdf", lowerCase)) {
                                        return C8207R.drawable.ic_pdf_file;
                                    }
                                    if (C26117w.m106852d("epub", lowerCase)) {
                                        return C8207R.drawable.ic_epub_file;
                                    }
                                    if (!C26117w.m106852d("xlsx", lowerCase) && !C26117w.m106852d("xls", lowerCase) && !C26117w.m106852d("xlsm", lowerCase) && !C26117w.m106852d("xltm", lowerCase) && !C26117w.m106852d("xlsb", lowerCase)) {
                                        if (C26117w.m106852d("txt", lowerCase)) {
                                            return C8207R.drawable.ic_txt_file;
                                        }
                                        if (C26117w.m106852d("pdz", lowerCase)) {
                                            return C8207R.drawable.ic_pdz_file;
                                        }
                                        if (!C26117w.m106852d("que", lowerCase) && !C26117w.m106852d("ti", lowerCase)) {
                                            return C8207R.drawable.ic_default_file;
                                        }
                                        return C8207R.drawable.ic_que_file;
                                    }
                                    return C8207R.drawable.ic_excel_file;
                                }
                                return C8207R.drawable.ic_audio_file;
                            }
                            return C8207R.drawable.ic_video_file;
                        }
                        return C8207R.drawable.ic_picture_file;
                    }
                    return C8207R.drawable.ic_rar_file;
                }
                return C8207R.drawable.ic_word_file;
            }
            return C8207R.drawable.ic_ppt_file;
        }
        return C8207R.drawable.ic_default_file;
    }

    /* renamed from: H */
    public static int m39448H(Context context, String name) {
        String strSubstring;
        if (!C26117w.m106867s(name)) {
            strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        } else {
            strSubstring = "";
        }
        if (!C26117w.m106867s(strSubstring)) {
            String lowerCase = strSubstring.toLowerCase();
            if (!C26117w.m106852d("ppt", lowerCase) && !C26117w.m106852d("pptx", lowerCase) && !C26117w.m106852d("pptm", lowerCase)) {
                if (!C26117w.m106852d("doc", lowerCase) && !C26117w.m106852d("docx", lowerCase)) {
                    if (!C26117w.m106852d("rar", lowerCase) && !C26117w.m106852d("zip", lowerCase)) {
                        if (!C26117w.m106852d("jpg", lowerCase) && !C26117w.m106852d("png", lowerCase) && !C26117w.m106852d("jpeg", lowerCase) && !C26117w.m106852d("psd", lowerCase) && !C26117w.m106852d("tiff", lowerCase) && !C26117w.m106852d("gif", lowerCase) && !C26117w.m106852d("bmp", lowerCase) && !C26117w.m106852d("heic", lowerCase)) {
                            if (!C26117w.m106852d("mp4", lowerCase) && !C26117w.m106852d("3gp", lowerCase) && !C26117w.m106852d("avi", lowerCase) && !C26117w.m106852d("rmvb", lowerCase) && !C26117w.m106852d("rm", lowerCase) && !C26117w.m106852d("asf", lowerCase) && !C26117w.m106852d("divx", lowerCase) && !C26117w.m106852d("mpg", lowerCase) && !C26117w.m106852d("mpeg", lowerCase) && !C26117w.m106852d("mpe", lowerCase) && !C26117w.m106852d("mkv", lowerCase) && !C26117w.m106852d("vob", lowerCase) && !C26117w.m106852d("flv", lowerCase) && !C26117w.m106852d("m4v", lowerCase) && !C26117w.m106852d("mov", lowerCase) && !C26117w.m106852d("f4v", lowerCase) && !C26117w.m106852d("wmv", lowerCase)) {
                                if (!C26117w.m106852d("mp3", lowerCase) && !C26117w.m106852d("wav", lowerCase) && !C26117w.m106852d("ogg", lowerCase) && !C26117w.m106852d("amr", lowerCase) && !C26117w.m106852d("mp3pro", lowerCase) && !C26117w.m106852d("ra", lowerCase) && !C26117w.m106852d("rma", lowerCase) && !C26117w.m106852d("real", lowerCase) && !C26117w.m106852d("midi", lowerCase) && !C26117w.m106852d("mid", lowerCase) && !C26117w.m106852d("mod", lowerCase) && !C26117w.m106852d("flac", lowerCase) && !C26117w.m106852d("ape", lowerCase) && !C26117w.m106852d("aac", lowerCase) && !C26117w.m106852d("aiff", lowerCase) && !C26117w.m106852d("m4a", lowerCase) && !C26117w.m106852d("wav", lowerCase) && !C26117w.m106852d("wma", lowerCase)) {
                                    if (C26117w.m106852d("pdf", lowerCase)) {
                                        return C8207R.drawable.ic_pdf_file;
                                    }
                                    if (C26117w.m106852d("epub", lowerCase)) {
                                        return C8207R.drawable.ic_epub_file;
                                    }
                                    if (!C26117w.m106852d("xlsx", lowerCase) && !C26117w.m106852d("xls", lowerCase) && !C26117w.m106852d("xlsm", lowerCase) && !C26117w.m106852d("xltm", lowerCase) && !C26117w.m106852d("xlsb", lowerCase)) {
                                        if (C26117w.m106852d("txt", lowerCase)) {
                                            return C8207R.drawable.ic_txt_file;
                                        }
                                        if (C26117w.m106852d("pdz", lowerCase)) {
                                            return C8207R.drawable.ic_pdz_file;
                                        }
                                        if (!C26117w.m106852d("que", lowerCase) && !C26117w.m106852d("ti", lowerCase)) {
                                            return C8207R.drawable.ic_default_file;
                                        }
                                        return C8207R.drawable.ic_que_file;
                                    }
                                    return C8207R.drawable.ic_excel_file;
                                }
                                return C8207R.drawable.ic_audio_file;
                            }
                            return C8207R.drawable.ic_video_file;
                        }
                        return C8207R.drawable.ic_picture_file;
                    }
                    return C8207R.drawable.ic_rar_file;
                }
                return C8207R.drawable.ic_word_file;
            }
            return C8207R.drawable.ic_ppt_file;
        }
        return C8207R.drawable.ic_default_file;
    }

    /* renamed from: I */
    public static String m39450I(AttCloudDiskFile cloudFile) {
        int iLastIndexOf;
        String suffix = cloudFile.getSuffix();
        if (C26117w.m106867s(suffix)) {
            String name = cloudFile.getName();
            if (C33960f.m137137m(name) && (iLastIndexOf = name.lastIndexOf(C3734b.f7400h)) >= 0) {
                String strSubstring = name.substring(iLastIndexOf + 1);
                if (C33960f.m137137m(strSubstring)) {
                    suffix = strSubstring;
                }
            }
        }
        if (C26117w.m106867s(suffix)) {
            return "ic_default_file";
        }
        String lowerCase = suffix.toLowerCase();
        if (!C26117w.m106852d("ppt", lowerCase) && !C26117w.m106852d("pptx", lowerCase) && !C26117w.m106852d("pptm", lowerCase)) {
            if (!C26117w.m106852d("doc", lowerCase) && !C26117w.m106852d("docx", lowerCase)) {
                if (!C26117w.m106852d("rar", lowerCase) && !C26117w.m106852d("zip", lowerCase)) {
                    if (!C26117w.m106852d("jpg", lowerCase.toLowerCase()) && !C26117w.m106852d("png", lowerCase.toLowerCase()) && !C26117w.m106852d("jpeg", lowerCase.toLowerCase()) && !C26117w.m106852d("psd", lowerCase.toLowerCase()) && !C26117w.m106852d("tiff", lowerCase.toLowerCase()) && !C26117w.m106852d("gif", lowerCase.toLowerCase()) && !C26117w.m106852d("bmp", lowerCase.toLowerCase())) {
                        if (!C26117w.m106852d("mp4", lowerCase.toLowerCase()) && !C26117w.m106852d("3gp", lowerCase.toLowerCase()) && !C26117w.m106852d("avi", lowerCase.toLowerCase()) && !C26117w.m106852d("rmvb", lowerCase.toLowerCase()) && !C26117w.m106852d("rm", lowerCase.toLowerCase()) && !C26117w.m106852d("asf", lowerCase.toLowerCase()) && !C26117w.m106852d("divx", lowerCase.toLowerCase()) && !C26117w.m106852d("mpg", lowerCase.toLowerCase()) && !C26117w.m106852d("mpeg", lowerCase.toLowerCase()) && !C26117w.m106852d("mpe", lowerCase.toLowerCase()) && !C26117w.m106852d("mkv", lowerCase.toLowerCase()) && !C26117w.m106852d("vob", lowerCase.toLowerCase()) && !C26117w.m106852d("flv", lowerCase.toLowerCase()) && !C26117w.m106852d("m4v", lowerCase.toLowerCase()) && !C26117w.m106852d("mov", lowerCase.toLowerCase()) && !C26117w.m106852d("f4v", lowerCase.toLowerCase()) && !C26117w.m106852d("wmv", lowerCase.toLowerCase())) {
                            if (!C26117w.m106852d("mp3", lowerCase.toLowerCase()) && !C26117w.m106852d("wav", lowerCase.toLowerCase()) && !C26117w.m106852d("ogg", lowerCase.toLowerCase()) && !C26117w.m106852d("amr", lowerCase.toLowerCase()) && !C26117w.m106852d("mp3pro", lowerCase.toLowerCase()) && !C26117w.m106852d("ra", lowerCase.toLowerCase()) && !C26117w.m106852d("rma", lowerCase.toLowerCase()) && !C26117w.m106852d("real", lowerCase.toLowerCase()) && !C26117w.m106852d("midi", lowerCase.toLowerCase()) && !C26117w.m106852d("mid", lowerCase.toLowerCase()) && !C26117w.m106852d("mod", lowerCase.toLowerCase()) && !C26117w.m106852d("flac", lowerCase.toLowerCase()) && !C26117w.m106852d("ape", lowerCase.toLowerCase()) && !C26117w.m106852d("aac", lowerCase.toLowerCase()) && !C26117w.m106852d("aiff", lowerCase.toLowerCase()) && !C26117w.m106852d("m4a", lowerCase.toLowerCase()) && !C26117w.m106852d("wav", lowerCase.toLowerCase()) && !C26117w.m106852d("wma", lowerCase.toLowerCase())) {
                                if (C26117w.m106852d("pdf", lowerCase)) {
                                    return "ic_pdf_file";
                                }
                                if (C26117w.m106852d("epub", lowerCase)) {
                                    return "ic_epub_file";
                                }
                                if (!C26117w.m106852d("xlsx", lowerCase) && !C26117w.m106852d("xls", lowerCase) && !C26117w.m106852d("xlsm", lowerCase) && !C26117w.m106852d("xltm", lowerCase) && !C26117w.m106852d("xlsb", lowerCase)) {
                                    if (C26117w.m106852d("txt", lowerCase)) {
                                        return "ic_txt_file";
                                    }
                                    if (C26117w.m106852d("pdz", lowerCase)) {
                                        return "ic_pdz_file";
                                    }
                                    if (!C26117w.m106852d("que", lowerCase) && !C26117w.m106852d("ti", lowerCase)) {
                                        return "ic_default_file";
                                    }
                                    return "ic_que_file";
                                }
                                return "ic_excel_file";
                            }
                            return "ic_audio_file";
                        }
                        return "ic_video_file";
                    }
                    return "ic_picture_file";
                }
                return "ic_rar_file";
            }
            return "ic_word_file";
        }
        return "ic_ppt_file";
    }

    /* renamed from: R */
    public static boolean m39459R(String name) {
        String strSubstring;
        if (C33960f.m137127c(name)) {
            return false;
        }
        try {
            if (!C26117w.m106867s(name)) {
                strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            } else {
                strSubstring = "";
            }
            if (!C26117w.m106867s(strSubstring)) {
                if (C26117w.m106852d("epub", strSubstring.toLowerCase())) {
                    return true;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return false;
    }

    /* renamed from: h */
    public static Attachment m39482h(CloudDiskFile1 cloudDiskFile) {
        return C13449m.m51851l(cloudDiskFile);
    }

    /* renamed from: j0 */
    public static boolean m39487j0(String suffix) {
        String lowerCase = suffix.toLowerCase();
        if (!C26117w.m106852d("ppt", lowerCase) && !C26117w.m106852d("pptx", lowerCase) && !C26117w.m106852d("pptm", lowerCase)) {
            return false;
        }
        return true;
    }

    /* renamed from: s0 */
    public static boolean m39505s0(YunPan yunpan) {
        if (C26117w.m106852d(yunpan.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
            return true;
        }
        return false;
    }

    /* renamed from: t */
    public static Attachment m39506t(CloudDiskFile1 cloudDiskFile) {
        Attachment attachment;
        Attachment attachment2 = null;
        if (!m39513w0(cloudDiskFile)) {
            return null;
        }
        try {
            attachment = new Attachment();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            attachment.setAttachmentType(29);
            AttVideo attVideo = new AttVideo();
            attVideo.setCoverUrl(cloudDiskFile.getThumbnail());
            attVideo.setCreateTime(System.currentTimeMillis());
            try {
                attVideo.setFileLength((long) Double.parseDouble(cloudDiskFile.getSize()));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            attVideo.setObjectId2(cloudDiskFile.getObjectId());
            attVideo.setVideoLength(cloudDiskFile.getDuration());
            attVideo.setResid(cloudDiskFile.getResid());
            attVideo.setObjectId(cloudDiskFile.getCrc());
            attVideo.setFileTitle(cloudDiskFile.getName());
            attVideo.setIsMirror(cloudDiskFile.getIsMirror());
            attVideo.setFid(cloudDiskFile.getFid());
            attVideo.setMirrorConfig(cloudDiskFile.getMirrorConfig());
            attachment.setAtt_video(attVideo);
            return attachment;
        } catch (Exception e13) {
            e = e13;
            attachment2 = attachment;
            e.printStackTrace();
            return attachment2;
        }
    }

    /* renamed from: v */
    public static Attachment m39510v(Attachment attachmentCloudDiskFile) {
        Attachment attachment = null;
        if (!m39454M(attachmentCloudDiskFile)) {
            return null;
        }
        try {
            AttCloudDiskFile att_clouddisk = attachmentCloudDiskFile.getAtt_clouddisk();
            Attachment attachment2 = new Attachment();
            try {
                attachment2.setAttachmentType(26);
                AttVoice attVoice = new AttVoice();
                attVoice.setCreateTime(System.currentTimeMillis());
                try {
                    attVoice.setFileLength((long) Double.parseDouble(att_clouddisk.getSize()));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                attVoice.setObjectId2(att_clouddisk.getObjectId());
                if (C33960f.m137127c(att_clouddisk.getObjectId())) {
                    attVoice.setObjectId2(att_clouddisk.getFileId());
                }
                attVoice.setObjectId(att_clouddisk.getCrc());
                attVoice.setFileTitle(att_clouddisk.getName());
                attVoice.setVoiceLength(att_clouddisk.getDuration());
                attVoice.setTitleEdited(1);
                attVoice.setIsMirror(att_clouddisk.getIsMirror());
                attVoice.setFid(att_clouddisk.getFid());
                attVoice.setMirrorConfig(att_clouddisk.getMirrorConfig());
                attachment2.setAtt_voice(attVoice);
                attachment2.setCid(attachmentCloudDiskFile.getCid());
                return attachment2;
            } catch (Exception e12) {
                e = e12;
                attachment = attachment2;
                e.printStackTrace();
                return attachment;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    /* renamed from: w */
    public static Attachment m39512w(CloudDiskFile1 cloudDiskFile) {
        Attachment attachment;
        Attachment attachment2 = null;
        if (!m39455N(cloudDiskFile)) {
            return null;
        }
        try {
            attachment = new Attachment();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            attachment.setAttachmentType(26);
            AttVoice attVoice = new AttVoice();
            attVoice.setCreateTime(System.currentTimeMillis());
            try {
                attVoice.setFileLength((long) Double.parseDouble(cloudDiskFile.getSize()));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            attVoice.setObjectId2(cloudDiskFile.getObjectId());
            attVoice.setObjectId(cloudDiskFile.getCrc());
            attVoice.setFileTitle(cloudDiskFile.getName());
            attVoice.setVoiceLength(cloudDiskFile.getDuration());
            attVoice.setIsMirror(cloudDiskFile.getIsMirror());
            attVoice.setFid(cloudDiskFile.getFid());
            attVoice.setMirrorConfig(cloudDiskFile.getMirrorConfig());
            attachment.setAtt_voice(attVoice);
            return attachment;
        } catch (Exception e13) {
            e = e13;
            attachment2 = attachment;
            e.printStackTrace();
            return attachment2;
        }
    }

    /* renamed from: z0 */
    public static boolean m39519z0(String name) {
        String strSubstring;
        if (C33960f.m137127c(name)) {
            return false;
        }
        if (name.lastIndexOf(C3734b.f7400h) != -1) {
            strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        } else {
            strSubstring = null;
        }
        if (!C26117w.m106867s(strSubstring)) {
            String lowerCase = strSubstring.toLowerCase();
            if (C26117w.m106852d("mp4", lowerCase) || C26117w.m106852d("3gp", lowerCase) || C26117w.m106852d("avi", lowerCase) || C26117w.m106852d("rmvb", lowerCase) || C26117w.m106852d("rm", lowerCase) || C26117w.m106852d("asf", lowerCase) || C26117w.m106852d("divx", lowerCase) || C26117w.m106852d("mpg", lowerCase) || C26117w.m106852d("mpeg", lowerCase) || C26117w.m106852d("mpe", lowerCase) || C26117w.m106852d("mkv", lowerCase) || C26117w.m106852d("vob", lowerCase) || C26117w.m106852d("flv", lowerCase) || C26117w.m106852d("m4v", lowerCase) || C26117w.m106852d("mov", lowerCase) || C26117w.m106852d("f4v", lowerCase) || C26117w.m106852d("wmv", lowerCase)) {
                return true;
            }
        }
        return false;
    }
}
