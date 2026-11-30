package a;

import android.os.IBinder;
import android.os.Parcel;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class xa1 extends xk1 {
    public static final String E = "com.qualcomm.qti.IPerfManager";
    public static final String F = "vendor.perfservice";
    public static final HashMap G = new HashMap();

    public static void X1() {
        try {
            IBinder u0 = xk1.u0(F);
            if (u0 == null) {
                return;
            }
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(E);
                u0.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                obtain2.readInt();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void Y1(int i, int i2) {
        int i3;
        if (i == 0) {
            i3 = 1082130688;
        } else if (i == 1) {
            i3 = 1082130432;
        } else if (i != 2) {
            return;
        } else {
            i3 = 1082130944;
        }
        Z1(i3, i2 / 1000);
    }

    public static void Z1(int i, int i2) {
        Parcel obtain;
        Parcel obtain2;
        HashMap hashMap = G;
        Integer num = (Integer) hashMap.get(Integer.valueOf(i));
        String str = E;
        String str2 = F;
        if (num != null) {
            try {
                IBinder u0 = xk1.u0(str2);
                if (u0 != null) {
                    obtain = Parcel.obtain();
                    obtain2 = Parcel.obtain();
                    try {
                        obtain.writeInterfaceToken(str);
                        obtain.writeInt(i);
                        u0.transact(2, obtain, obtain2, 0);
                        obtain2.readException();
                        obtain2.readInt();
                        obtain2.recycle();
                        obtain.recycle();
                    } finally {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        int[] iArr = {i, i2};
        int i3 = -1;
        try {
            IBinder u02 = xk1.u0(str2);
            if (u02 != null) {
                obtain = Parcel.obtain();
                obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(str);
                    obtain.writeInt(i);
                    obtain.writeInt(2);
                    obtain.writeIntArray(iArr);
                    u02.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    i3 = readInt;
                } finally {
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        hashMap.put(Integer.valueOf(i), Integer.valueOf(i3));
    }
}
