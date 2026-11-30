package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import com.omarea.krscript.model.ShellHandlerBase;
import defpackage.O;
import defpackage.P;
import java.nio.charset.Charset;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* loaded from: res/8L.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(O o) {
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.f788a;
        if (o.e(1)) {
            i = ((P) o).e.readInt();
        }
        iconCompat.f788a = i;
        byte[] bArr = iconCompat.c;
        if (o.e(2)) {
            Parcel parcel = ((P) o).e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = o.f(iconCompat.d, 3);
        int i2 = iconCompat.e;
        if (o.e(4)) {
            i2 = ((P) o).e.readInt();
        }
        iconCompat.e = i2;
        int i3 = iconCompat.f;
        if (o.e(5)) {
            i3 = ((P) o).e.readInt();
        }
        iconCompat.f = i3;
        iconCompat.g = (ColorStateList) o.f(iconCompat.g, 6);
        String str = iconCompat.i;
        if (o.e(7)) {
            str = ((P) o).e.readString();
        }
        iconCompat.i = str;
        String str2 = iconCompat.j;
        if (o.e(8)) {
            str2 = ((P) o).e.readString();
        }
        iconCompat.j = str2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.f788a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case ShellHandlerBase.EVENT_START /* 0 */:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.f788a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                String str3 = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str3;
                if (iconCompat.f788a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, O o) {
        o.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.f788a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f788a;
        if (-1 != i) {
            o.g(1);
            ((P) o).e.writeInt(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            o.g(2);
            int length = bArr.length;
            Parcel parcel = ((P) o).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            o.g(3);
            ((P) o).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            o.g(4);
            ((P) o).e.writeInt(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            o.g(5);
            ((P) o).e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            o.g(6);
            ((P) o).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            o.g(7);
            ((P) o).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            o.g(8);
            ((P) o).e.writeString(str2);
        }
    }
}
