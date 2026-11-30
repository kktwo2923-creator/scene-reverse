package defpackage;

import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ServiceManager;
import java.io.FileDescriptor;

/* loaded from: res/8L.dex */
public final class M implements IBinder, IBinder.DeathRecipient {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f4a;
    public IInterface b;

    public final IBinder a() {
        IBinder iBinder = this.f4a;
        if (iBinder != null) {
            return iBinder;
        }
        IBinder service = ServiceManager.getService("package");
        if (service == null) {
            return null;
        }
        try {
            service.linkToDeath(this, 0);
        } catch (Throwable unused) {
        }
        this.f4a = service;
        return service;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f4a.unlinkToDeath(this, 0);
        this.f4a = null;
        this.b = null;
    }

    @Override // android.os.IBinder
    public final void dump(FileDescriptor fileDescriptor, String[] strArr) {
        IBinder a2 = a();
        if (a2 != null) {
            a2.dump(fileDescriptor, strArr);
        }
    }

    @Override // android.os.IBinder
    public final void dumpAsync(FileDescriptor fileDescriptor, String[] strArr) {
        IBinder a2 = a();
        if (a2 != null) {
            a2.dumpAsync(fileDescriptor, strArr);
        }
    }

    @Override // android.os.IBinder
    public final String getInterfaceDescriptor() {
        IBinder a2 = a();
        if (a2 != null) {
            return a2.getInterfaceDescriptor();
        }
        return null;
    }

    @Override // android.os.IBinder
    public final boolean isBinderAlive() {
        IBinder a2 = a();
        if (a2 != null) {
            return a2.isBinderAlive();
        }
        return false;
    }

    @Override // android.os.IBinder
    public final void linkToDeath(IBinder.DeathRecipient deathRecipient, int i) {
        IBinder a2 = a();
        if (a2 != null) {
            a2.linkToDeath(deathRecipient, i);
        }
    }

    @Override // android.os.IBinder
    public final boolean pingBinder() {
        IBinder a2 = a();
        if (a2 != null) {
            return a2.pingBinder();
        }
        return false;
    }

    @Override // android.os.IBinder
    public final IInterface queryLocalInterface(String str) {
        IBinder a2 = a();
        if (a2 != null) {
            return a2.queryLocalInterface(str);
        }
        return null;
    }

    @Override // android.os.IBinder
    public final boolean transact(int i, Parcel parcel, Parcel parcel2, int i2) {
        IBinder a2 = a();
        if (a2 == null) {
            return false;
        }
        try {
            return a2.transact(i, parcel, parcel2, i2);
        } catch (DeadObjectException unused) {
            this.f4a = null;
            if (a() != null) {
                return a2.transact(i, parcel, parcel2, i2);
            }
            return false;
        }
    }

    @Override // android.os.IBinder
    public final boolean unlinkToDeath(IBinder.DeathRecipient deathRecipient, int i) {
        IBinder a2 = a();
        if (a2 != null) {
            return a2.unlinkToDeath(deathRecipient, i);
        }
        return false;
    }
}
