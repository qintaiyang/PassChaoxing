package org.junit.rules;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import org.junit.Assert;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TemporaryFolder extends ExternalResource {
    private static final int TEMP_DIR_ATTEMPTS = 10000;
    private static final String TMP_PREFIX = "junit";
    private final boolean assureDeletion;
    private File folder;
    private final File parentFolder;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private boolean assureDeletion;
        private File parentFolder;

        public Builder assureDeletion() {
            this.assureDeletion = true;
            return this;
        }

        public TemporaryFolder build() {
            return new TemporaryFolder(this);
        }

        public Builder parentFolder(File file) {
            this.parentFolder = file;
            return this;
        }
    }

    public TemporaryFolder() {
        this((File) null);
    }

    private static File createTemporaryFolderWithFileApi(File file) throws IOException {
        File file2 = null;
        int i11 = 0;
        while (i11 < 10000) {
            File fileCreateTempFile = File.createTempFile(TMP_PREFIX, ".tmp", file);
            File file3 = new File(fileCreateTempFile.toString().substring(0, r3.length() - 4));
            if (file3.mkdir()) {
                fileCreateTempFile.delete();
                return file3;
            }
            fileCreateTempFile.delete();
            i11++;
            file2 = file3;
        }
        throw new IOException("Unable to create temporary directory in: " + file.toString() + ". Tried 10000 times. Last attempted to create: " + file2.toString());
    }

    public File newFile(String str) throws IOException {
        File file = new File(getRoot(), str);
        if (file.createNewFile()) {
            return file;
        }
        throw new IOException("a file with the name '" + str + "' already exists in the test folder");
    }

    public File newFolder(String str) throws IOException {
        return newFolder(str);
    }

    public TemporaryFolder(File file) {
        this.parentFolder = file;
        this.assureDeletion = false;
    }

    public static Builder builder() {
        return new Builder();
    }

    private static File createTemporaryFolderIn(File file) throws IOException {
        try {
            return createTemporaryFolderWithNioApi(file);
        } catch (ClassNotFoundException unused) {
            return createTemporaryFolderWithFileApi(file);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            IOException iOException = new IOException("Failed to create temporary folder in " + file);
            iOException.initCause(cause);
            throw iOException;
        } catch (Exception e12) {
            throw new RuntimeException("Failed to create temporary folder in " + file, e12);
        }
    }

    private static File createTemporaryFolderWithNioApi(File file) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, NegativeArraySizeException, InvocationTargetException {
        Class<?> cls = Class.forName("java.nio.file.Files");
        Object objNewInstance = Array.newInstance(Class.forName("java.nio.file.attribute.FileAttribute"), 0);
        Class<?> cls2 = Class.forName("java.nio.file.Path");
        return (File) cls2.getDeclaredMethod("toFile", null).invoke(file != null ? cls.getDeclaredMethod("createTempDirectory", cls2, String.class, objNewInstance.getClass()).invoke(null, File.class.getDeclaredMethod("toPath", null).invoke(file, null), TMP_PREFIX, objNewInstance) : cls.getDeclaredMethod("createTempDirectory", String.class, objNewInstance.getClass()).invoke(null, TMP_PREFIX, objNewInstance), null);
    }

    private boolean tryDelete() {
        File file = this.folder;
        if (file == null) {
            return true;
        }
        return recursiveDelete(file);
    }

    public void create() throws IOException {
        this.folder = createTemporaryFolderIn(this.parentFolder);
    }

    public File getRoot() {
        File file = this.folder;
        if (file != null) {
            return file;
        }
        throw new IllegalStateException("the temporary folder has not yet been created");
    }

    public File newFolder(String... strArr) throws IOException {
        if (strArr.length == 0) {
            throw new IllegalArgumentException("must pass at least one path");
        }
        File root = getRoot();
        int i11 = 0;
        for (String str : strArr) {
            if (new File(str).isAbsolute()) {
                throw new IOException("folder path '" + str + "' is not a relative path");
            }
        }
        int length = strArr.length;
        boolean z11 = true;
        File file = null;
        File file2 = root;
        while (i11 < length) {
            File file3 = new File(file, strArr[i11]);
            File file4 = new File(root, file3.getPath());
            boolean zMkdirs = file4.mkdirs();
            if (!zMkdirs && !file4.isDirectory()) {
                if (file4.exists()) {
                    throw new IOException("a file with the path '" + file3.getPath() + "' exists");
                }
                throw new IOException("could not create a folder with the path '" + file3.getPath() + "'");
            }
            i11++;
            file2 = file4;
            z11 = zMkdirs;
            file = file3;
        }
        if (z11) {
            return file2;
        }
        throw new IOException("a folder with the path '" + file.getPath() + "' already exists");
    }

    private boolean recursiveDelete(File file) {
        if (file.delete()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (!recursiveDelete(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    @Override // org.junit.rules.ExternalResource
    public void after() {
        delete();
    }

    @Override // org.junit.rules.ExternalResource
    public void before() throws Throwable {
        create();
    }

    public void delete() {
        if (!tryDelete() && this.assureDeletion) {
            Assert.fail("Unable to clean up temporary folder " + this.folder);
        }
    }

    public File newFile() throws IOException {
        return File.createTempFile(TMP_PREFIX, null, getRoot());
    }

    public TemporaryFolder(Builder builder) {
        this.parentFolder = builder.parentFolder;
        this.assureDeletion = builder.assureDeletion;
    }

    public File newFolder() throws IOException {
        return createTemporaryFolderIn(getRoot());
    }
}
