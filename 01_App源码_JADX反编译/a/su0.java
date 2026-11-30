package a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.services.EditorFileService;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public abstract class su0 extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        gc0 gc0Var;
        byte[] bArr;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.omarea.editor.service.IEditorFileService");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.omarea.editor.service.IEditorFileService");
            return true;
        }
        switch (i) {
            case 1:
                String readString = parcel.readString();
                xk1.A(readString, "path");
                EditorFileService editorFileService = ((ic0) this).f242a;
                File file = EditorFileService.f(editorFileService, readString).f178a;
                try {
                    if (file.length() <= 921600) {
                        byte[] X0 = xk1.X0(file);
                        EditorFileService.e(editorFileService, readString);
                        parcel2.writeNoException();
                        parcel2.writeByteArray(X0);
                        return true;
                    }
                    throw new IOException("文件过大（" + file.length() + " 字节），整体读取上限 921600 字节，请使用分块接口");
                } catch (Throwable th) {
                    EditorFileService.e(editorFileService, readString);
                    throw th;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                String readString2 = parcel.readString();
                byte[] createByteArray = parcel.createByteArray();
                ic0 ic0Var = (ic0) this;
                xk1.A(readString2, "path");
                xk1.A(createByteArray, "data");
                if (createByteArray.length > 921600) {
                    throw new IOException(dl1.f("内容过大（", createByteArray.length, " 字节），整体写入上限 921600 字节，请使用分块接口"));
                }
                long length = createByteArray.length;
                EditorFileService editorFileService2 = ic0Var.f242a;
                EditorFileService.b(editorFileService2, readString2, length);
                try {
                    EditorFileService.a(editorFileService2, readString2, createByteArray);
                    EditorFileService.c(editorFileService2, readString2);
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                } catch (Exception e) {
                    EditorFileService.d(editorFileService2, readString2);
                    throw e;
                }
            case 3:
                String readString3 = parcel.readString();
                xk1.A(readString3, "path");
                EditorFileService editorFileService3 = ((ic0) this).f242a;
                long length2 = EditorFileService.f(editorFileService3, readString3).f178a.length();
                if (length2 <= 33554432) {
                    parcel2.writeNoException();
                    parcel2.writeLong(length2);
                    return true;
                }
                EditorFileService.e(editorFileService3, readString3);
                throw new IOException("文件过大（" + length2 + " 字节），超过单文件上限 33554432 字节");
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                String readString4 = parcel.readString();
                long readLong = parcel.readLong();
                int readInt = parcel.readInt();
                xk1.A(readString4, "path");
                EditorFileService editorFileService4 = ((ic0) this).f242a;
                synchronized (editorFileService4.e) {
                    gc0Var = (gc0) editorFileService4.c.get(readString4);
                }
                if (gc0Var == null) {
                    throw new IOException("读取会话不存在或已关闭：".concat(readString4));
                }
                if (readInt <= 0 || readInt > 262144) {
                    throw new IOException(dl1.f("分块大小非法：", readInt, "（上限 262144）"));
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(gc0Var.f178a, "r");
                try {
                    if (readLong >= randomAccessFile.length()) {
                        bArr = new byte[0];
                        xk1.D(randomAccessFile, null);
                    } else {
                        bArr = new byte[(int) Math.min(readInt, randomAccessFile.length() - readLong)];
                        randomAccessFile.seek(readLong);
                        randomAccessFile.readFully(bArr);
                        xk1.D(randomAccessFile, null);
                    }
                    parcel2.writeNoException();
                    parcel2.writeByteArray(bArr);
                    return true;
                } finally {
                }
            case 5:
                String readString5 = parcel.readString();
                xk1.A(readString5, "path");
                EditorFileService.e(((ic0) this).f242a, readString5);
                parcel2.writeNoException();
                return true;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                String readString6 = parcel.readString();
                long readLong2 = parcel.readLong();
                ic0 ic0Var2 = (ic0) this;
                xk1.A(readString6, "path");
                if (readLong2 < 0 || readLong2 > 33554432) {
                    throw new IOException("内容过大（" + readLong2 + " 字节），超过单文件上限 33554432 字节");
                }
                EditorFileService.b(ic0Var2.f242a, readString6, readLong2);
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 7:
                String readString7 = parcel.readString();
                byte[] createByteArray2 = parcel.createByteArray();
                ic0 ic0Var3 = (ic0) this;
                xk1.A(readString7, "path");
                xk1.A(createByteArray2, "data");
                if (createByteArray2.length > 262144) {
                    throw new IOException(dl1.f("分块大小非法：", createByteArray2.length, "（上限 262144）"));
                }
                EditorFileService.a(ic0Var3.f242a, readString7, createByteArray2);
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 8:
                String readString8 = parcel.readString();
                EditorFileService editorFileService5 = ((ic0) this).f242a;
                xk1.A(readString8, "path");
                try {
                    EditorFileService.c(editorFileService5, readString8);
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                } catch (Exception e2) {
                    EditorFileService.d(editorFileService5, readString8);
                    throw e2;
                }
            case 9:
                String readString9 = parcel.readString();
                xk1.A(readString9, "path");
                EditorFileService.d(((ic0) this).f242a, readString9);
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
