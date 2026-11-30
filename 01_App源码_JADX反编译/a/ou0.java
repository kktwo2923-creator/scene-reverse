package a;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class ou0 implements qu0 {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f447a;

    public final boolean a(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.omarea.vaddin.IAppConfigAidlInterface");
            obtain.writeString(str);
            obtain.writeInt(0);
            this.f447a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f447a;
    }

    public final String b(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.omarea.vaddin.IAppConfigAidlInterface");
            obtain.writeString(str);
            obtain.writeString("{}");
            this.f447a.transact(9, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean c(String str, boolean z) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.omarea.vaddin.IAppConfigAidlInterface");
            obtain.writeString(str);
            obtain.writeInt(z ? 1 : 0);
            this.f447a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean d(String str, String str2) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.omarea.vaddin.IAppConfigAidlInterface");
            obtain.writeString(str);
            obtain.writeString(str2);
            this.f447a.transact(5, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
