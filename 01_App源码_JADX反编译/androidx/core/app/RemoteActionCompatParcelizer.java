package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.O;
import defpackage.P;
import defpackage.Q;
import java.lang.reflect.InvocationTargetException;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* loaded from: res/8L.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(O o) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Q q = remoteActionCompat.f787a;
        boolean z = true;
        if (o.e(1)) {
            o.getClass();
            String readString = ((P) o).e.readString();
            if (readString == null) {
                q = null;
            } else {
                try {
                    q = (Q) o.c(readString).invoke(null, o.a());
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
                } catch (NoSuchMethodException e3) {
                    throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
                } catch (InvocationTargetException e4) {
                    if (e4.getCause() instanceof RuntimeException) {
                        throw ((RuntimeException) e4.getCause());
                    }
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
            }
        }
        remoteActionCompat.f787a = (IconCompat) q;
        CharSequence charSequence = remoteActionCompat.b;
        if (o.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((P) o).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (o.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((P) o).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) o.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (o.e(5)) {
            z2 = ((P) o).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!o.e(6)) {
            z = z3;
        } else if (((P) o).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, O o) {
        o.getClass();
        IconCompat iconCompat = remoteActionCompat.f787a;
        o.g(1);
        o.h(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        o.g(2);
        Parcel parcel = ((P) o).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        o.g(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        o.g(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        o.g(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        o.g(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
