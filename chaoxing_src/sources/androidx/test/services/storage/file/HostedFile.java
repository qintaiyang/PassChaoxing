package androidx.test.services.storage.file;

import android.net.Uri;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.services.storage.TestStorageConstants;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class HostedFile {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FileHost {
        TEST_FILE(TestStorageConstants.TEST_RUNFILES_PROVIDER_AUTHORITY, false),
        EXPORT_PROPERTIES(TestStorageConstants.OUTPUT_PROPERTIES_PROVIDER_AUTHORITY, true),
        OUTPUT(TestStorageConstants.TEST_OUTPUT_PROVIDER_AUTHORITY, true),
        INTERNAL_USE_ONLY(TestStorageConstants.INTERNAL_USE_PROVIDER_AUTHORITY, true);

        private final String authority;
        private final boolean writeable;

        public String getAuthority() {
            return this.authority;
        }

        public boolean isWritable() {
            return this.writeable;
        }

        FileHost(String authority, boolean writeable) {
            this.authority = (String) HostedFile.checkNotNull(authority);
            this.writeable = writeable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FileType {
        FILE(C39598f.f143720f),
        DIRECTORY("d");

        private String type;

        public String getTypeCode() {
            return this.type;
        }

        FileType(String type) {
            this.type = (String) HostedFile.checkNotNull(type);
        }

        public static FileType fromTypeCode(String type) {
            for (FileType fileType : values()) {
                if (fileType.getTypeCode().equals(type)) {
                    return fileType;
                }
            }
            throw new IllegalArgumentException("unknown type: " + type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum HostedFileColumn {
        NAME("name", String.class, 3, 0),
        TYPE("type", String.class, 3, 1),
        SIZE("size", Long.class, 1, 2),
        DATA("_data", Byte[].class, 4, 3),
        DISPLAY_NAME("_display_name", String.class, 3, 4),
        SIZE_2("_size", Long.class, 2, 5);

        private final int androidType;
        private final String columnName;
        private final Class<?> columnType;
        private final int position;

        public int getAndroidType() {
            return this.androidType;
        }

        public String getColumnName() {
            return this.columnName;
        }

        public Class<?> getColumnType() {
            return this.columnType;
        }

        public int getPosition() {
            return this.position;
        }

        HostedFileColumn(String columnName, Class columnType, int androidType, int position) {
            this.columnName = (String) HostedFile.checkNotNull(columnName);
            this.columnType = (Class) HostedFile.checkNotNull(columnType);
            this.androidType = androidType;
            this.position = position;
        }

        public static String[] getColumnNames() {
            HostedFileColumn[] hostedFileColumnArrValues = values();
            int length = hostedFileColumnArrValues.length;
            String[] strArr = new String[length];
            for (int i11 = 0; i11 < length; i11++) {
                strArr[i11] = hostedFileColumnArrValues[i11].getColumnName();
            }
            return strArr;
        }
    }

    public static Uri buildUri(FileHost host, String fileName) {
        return new Uri.Builder().scheme("content").authority(host.getAuthority()).path(fileName).build();
    }

    private HostedFile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T checkNotNull(T reference) {
        reference.getClass();
        return reference;
    }
}
