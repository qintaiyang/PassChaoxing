package com.umeng.socialize.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.social.tool.UMImageMark;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.p461c.p462a.C31354a;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.UmengText;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMImage extends BaseMediaObject {
    public static int BINARY_IMAGE = 5;
    public static int BITMAP_IMAGE = 4;
    public static int FILE_IMAGE = 1;
    public static int MAX_HEIGHT = 1024;
    public static int MAX_WIDTH = 768;
    public static int RES_IMAGE = 3;
    public static int URL_IMAGE = 2;
    public Bitmap.CompressFormat compressFormat;
    public CompressStyle compressStyle;

    /* renamed from: f */
    private ConfiguredConvertor f120724f;

    /* renamed from: g */
    private UMImage f120725g;

    /* renamed from: h */
    private UMImageMark f120726h;

    /* renamed from: i */
    private int f120727i;
    public boolean isLoadImgByCompress;

    /* renamed from: j */
    private boolean f120728j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BinaryConvertor extends ConfiguredConvertor {

        /* renamed from: b */
        private byte[] f120730b;

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public String asUrl() {
            return null;
        }

        public BinaryConvertor(byte[] bArr) {
            this.f120730b = bArr;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public byte[] asBinary() {
            return this.f120730b;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public Bitmap asBitmap() {
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127084a(asBinary());
            }
            return null;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public File asFile() {
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127093b(asBinary());
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BitmapConvertor extends ConfiguredConvertor {

        /* renamed from: b */
        private Bitmap f120732b;

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public String asUrl() {
            return null;
        }

        public BitmapConvertor(Bitmap bitmap) {
            this.f120732b = bitmap;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public byte[] asBinary() {
            return C31354a.m127087a(this.f120732b, UMImage.this.compressFormat);
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public Bitmap asBitmap() {
            return this.f120732b;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public File asFile() {
            byte[] bArrM127087a = C31354a.m127087a(this.f120732b, UMImage.this.compressFormat);
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127093b(bArrM127087a);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CompressStyle {
        SCALE,
        QUALITY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class ConfiguredConvertor implements IImageConvertor {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class FileConvertor extends ConfiguredConvertor {

        /* renamed from: b */
        private File f120735b;

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public String asUrl() {
            return null;
        }

        public FileConvertor(File file) {
            this.f120735b = file;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public byte[] asBinary() {
            return C31354a.m127089a(this.f120735b, UMImage.this.compressFormat);
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public File asFile() {
            return this.f120735b;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public Bitmap asBitmap() {
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127084a(UMImage.this.asBinImage());
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IImageConvertor {
        byte[] asBinary();

        Bitmap asBitmap();

        File asFile();

        String asUrl();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ResConvertor extends ConfiguredConvertor {

        /* renamed from: b */
        private Context f120737b;

        /* renamed from: c */
        private int f120738c;

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public String asUrl() {
            return null;
        }

        public ResConvertor(Context context, int i11) {
            this.f120737b = context;
            this.f120738c = i11;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public byte[] asBinary() {
            Context context = this.f120737b;
            int i11 = this.f120738c;
            UMImage uMImage = UMImage.this;
            return C31354a.m127086a(context, i11, uMImage.isLoadImgByCompress, uMImage.compressFormat);
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public Bitmap asBitmap() {
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127084a(asBinary());
            }
            return null;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public File asFile() {
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127093b(asBinary());
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class UrlConvertor extends ConfiguredConvertor {

        /* renamed from: b */
        private String f120740b;

        public UrlConvertor(String str) {
            this.f120740b = str;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public byte[] asBinary() {
            return C31354a.m127090a(this.f120740b);
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public String asUrl() {
            return this.f120740b;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public Bitmap asBitmap() {
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127084a(asBinary());
            }
            return null;
        }

        @Override // com.umeng.socialize.media.UMImage.IImageConvertor
        public File asFile() {
            if (SocializeUtils.assertBinaryInvalid(asBinary())) {
                return C31354a.m127093b(asBinary());
            }
            return null;
        }
    }

    public UMImage(Context context, File file) {
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127125a(context, file);
    }

    /* renamed from: a */
    private float m127120a(float f11, float f12, float f13, float f14) {
        if (f11 <= f14 && f12 <= f14) {
            return -1.0f;
        }
        float f15 = f11 / f13;
        float f16 = f12 / f14;
        return f15 > f16 ? f15 : f16;
    }

    /* renamed from: a */
    private void m127125a(Context context, Object obj) {
        m127126a(context, obj, null);
    }

    /* renamed from: b */
    private void m127128b(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                bitmap.recycle();
            } catch (Exception e11) {
                SLog.error(e11);
            }
        }
    }

    public byte[] asBinImage() {
        ConfiguredConvertor configuredConvertor = this.f120724f;
        if (configuredConvertor == null) {
            return null;
        }
        return configuredConvertor.asBinary();
    }

    public Bitmap asBitmap() {
        ConfiguredConvertor configuredConvertor = this.f120724f;
        if (configuredConvertor == null) {
            return null;
        }
        return configuredConvertor.asBitmap();
    }

    public File asFileImage() {
        ConfiguredConvertor configuredConvertor = this.f120724f;
        if (configuredConvertor == null) {
            return null;
        }
        return configuredConvertor.asFile();
    }

    public String asUrlImage() {
        ConfiguredConvertor configuredConvertor = this.f120724f;
        if (configuredConvertor == null) {
            return null;
        }
        return configuredConvertor.asUrl();
    }

    public int getImageStyle() {
        return this.f120727i;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public UMediaObject.MediaType getMediaType() {
        return UMediaObject.MediaType.IMAGE;
    }

    @Override // com.umeng.socialize.media.BaseMediaObject
    public UMImage getThumbImage() {
        return this.f120725g;
    }

    public boolean isHasWaterMark() {
        return this.f120728j;
    }

    @Override // com.umeng.socialize.media.BaseMediaObject
    public void setThumb(UMImage uMImage) {
        this.f120725g = uMImage;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public final Map<String, Object> toUrlExtraParams() {
        HashMap map = new HashMap();
        if (isUrlMedia()) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FURL, this.f120703a);
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FTYPE, getMediaType());
        }
        return map;
    }

    /* renamed from: a */
    private void m127126a(Context context, Object obj, UMImageMark uMImageMark) {
        Bitmap bitmapM127123a;
        if (uMImageMark != null) {
            this.f120728j = true;
            this.f120726h = uMImageMark;
            uMImageMark.setContext(context);
        }
        if (ContextUtil.getContext() == null) {
            ContextUtil.setContext(context.getApplicationContext());
        }
        if (obj instanceof File) {
            this.f120727i = FILE_IMAGE;
            this.f120724f = new FileConvertor((File) obj);
            return;
        }
        if (obj instanceof String) {
            this.f120727i = URL_IMAGE;
            this.f120724f = new UrlConvertor((String) obj);
            return;
        }
        if (obj instanceof Integer) {
            this.f120727i = RES_IMAGE;
            bitmapM127123a = isHasWaterMark() ? m127121a(context, ((Integer) obj).intValue()) : null;
            if (bitmapM127123a != null) {
                this.f120724f = new BitmapConvertor(bitmapM127123a);
                return;
            } else {
                this.f120724f = new ResConvertor(context.getApplicationContext(), ((Integer) obj).intValue());
                return;
            }
        }
        if (obj instanceof byte[]) {
            this.f120727i = BINARY_IMAGE;
            bitmapM127123a = isHasWaterMark() ? m127124a((byte[]) obj) : null;
            if (bitmapM127123a != null) {
                this.f120724f = new BitmapConvertor(bitmapM127123a);
                return;
            } else {
                this.f120724f = new BinaryConvertor((byte[]) obj);
                return;
            }
        }
        if (obj instanceof Bitmap) {
            this.f120727i = BITMAP_IMAGE;
            bitmapM127123a = isHasWaterMark() ? m127123a((Bitmap) obj, true) : null;
            if (bitmapM127123a == null) {
                bitmapM127123a = (Bitmap) obj;
            }
            this.f120724f = new BitmapConvertor(bitmapM127123a);
            return;
        }
        if (obj != null) {
            SLog.m127187E(UmengText.IMAGE.UNKNOW_UMIMAGE + obj.getClass().getSimpleName());
            return;
        }
        SLog.m127187E(UmengText.IMAGE.UNKNOW_UMIMAGE + "null");
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public byte[] toByte() {
        return asBinImage();
    }

    public UMImage(Context context, String str) {
        super(str);
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127125a((Context) new WeakReference(context).get(), str);
    }

    public UMImage(Context context, int i11) {
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127125a(context, Integer.valueOf(i11));
    }

    public UMImage(Context context, byte[] bArr) {
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127125a(context, bArr);
    }

    public UMImage(Context context, Bitmap bitmap) {
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127125a(context, bitmap);
    }

    /* renamed from: a */
    private Bitmap m127123a(Bitmap bitmap, boolean z11) {
        if (this.f120726h == null) {
            return bitmap;
        }
        if (bitmap == null) {
            return null;
        }
        if (z11) {
            try {
                bitmap = m127122a(bitmap);
            } catch (Exception e11) {
                SLog.error(e11);
                return null;
            }
        }
        return this.f120726h.compound(bitmap);
    }

    public UMImage(Context context, Bitmap bitmap, UMImageMark uMImageMark) {
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127126a(context, bitmap, uMImageMark);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0037: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:13:0x0037 */
    /* renamed from: a */
    private Bitmap m127121a(Context context, int i11) throws Throwable {
        Closeable closeable;
        InputStream inputStreamOpenRawResource;
        Closeable closeable2 = null;
        if (i11 != 0 && context != null) {
            try {
                if (this.f120726h != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        inputStreamOpenRawResource = context.getResources().openRawResource(i11);
                        try {
                            NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenRawResource, null, options);
                            m127127a(inputStreamOpenRawResource);
                            int iM127120a = (int) m127120a(options.outWidth, options.outHeight, MAX_WIDTH, MAX_HEIGHT);
                            if (iM127120a > 0) {
                                options.inSampleSize = iM127120a;
                            }
                            options.inJustDecodeBounds = false;
                            inputStreamOpenRawResource = context.getResources().openRawResource(i11);
                            Bitmap bitmapM127123a = m127123a(NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenRawResource, null, options), false);
                            m127127a(inputStreamOpenRawResource);
                            return bitmapM127123a;
                        } catch (Exception e11) {
                            e = e11;
                            SLog.error(e);
                            m127127a(inputStreamOpenRawResource);
                            return null;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        inputStreamOpenRawResource = null;
                    } catch (Throwable th2) {
                        th = th2;
                        m127127a(closeable2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                closeable2 = closeable;
            }
        }
        return null;
    }

    public UMImage(Context context, int i11, UMImageMark uMImageMark) {
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127126a(context, Integer.valueOf(i11), uMImageMark);
    }

    public UMImage(Context context, byte[] bArr, UMImageMark uMImageMark) {
        this.f120724f = null;
        this.isLoadImgByCompress = true;
        this.compressStyle = CompressStyle.SCALE;
        this.compressFormat = Bitmap.CompressFormat.JPEG;
        this.f120727i = 0;
        m127126a(context, bArr, uMImageMark);
    }

    /* renamed from: a */
    private void m127127a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e11) {
                SLog.error(e11);
            }
        }
    }

    /* renamed from: a */
    private Bitmap m127124a(byte[] bArr) {
        if (bArr != null && this.f120726h != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
                int iM127120a = (int) m127120a(options.outWidth, options.outHeight, MAX_WIDTH, MAX_HEIGHT);
                if (iM127120a > 0) {
                    options.inSampleSize = iM127120a;
                }
                options.inJustDecodeBounds = false;
                return m127123a(NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options), false);
            } catch (Exception e11) {
                SLog.error(e11);
            }
        }
        return null;
    }

    /* renamed from: a */
    private Bitmap m127122a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float fM127120a = m127120a(width, height, MAX_WIDTH, MAX_HEIGHT);
        if (fM127120a < 0.0f) {
            return bitmap;
        }
        float f11 = 1.0f / fM127120a;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        m127128b(bitmap);
        return bitmapCreateBitmap;
    }
}
