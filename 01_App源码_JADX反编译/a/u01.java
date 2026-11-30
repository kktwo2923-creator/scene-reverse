package a;

import android.os.IBinder;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class u01 extends xk1 {
    public static final String E = "com.mediatek.powerhalmgr.IPowerHalMgr";
    public static final String F = "power_hal_mgr_service";
    public static final HashMap G = new HashMap();

    public static void X1() {
        HashMap hashMap = G;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Y1(((Integer) ((Map.Entry) it.next()).getValue()).intValue());
        }
        hashMap.clear();
    }

    public static void Y1(int i) {
        try {
            IBinder u0 = xk1.u0(F);
            if (u0 == null) {
                return;
            }
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(E);
                obtain.writeInt(i);
                u0.transact(23, obtain, obtain2, 0);
                obtain2.readException();
                obtain2.readInt();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        } catch (Exception unused) {
        }
    }

    public static void Z1(int i, int i2) {
        int i3;
        if (i == 0) {
            i3 = 4194304;
        } else if (i == 1) {
            i3 = 4194560;
        } else if (i != 2) {
            return;
        } else {
            i3 = 4194816;
        }
        a2(i3, i2);
    }

    public static void a2(int i, int i2) {
        HashMap hashMap = G;
        if (((Integer) hashMap.get(Integer.valueOf(i))) != null) {
            Y1(i);
        }
        int[] iArr = {i, i2};
        int i3 = -1;
        try {
            IBinder u0 = xk1.u0(F);
            if (u0 != null) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(E);
                    obtain.writeInt(i);
                    obtain.writeInt(0);
                    obtain.writeIntArray(iArr);
                    u0.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    i3 = readInt;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
        hashMap.put(Integer.valueOf(i), Integer.valueOf(i3));
    }
}
