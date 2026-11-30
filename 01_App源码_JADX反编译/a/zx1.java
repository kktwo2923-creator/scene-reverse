package a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class zx1 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ql f783a;
    public final /* synthetic */ Runnable b;

    public zx1(ql qlVar, Runnable runnable) {
        this.f783a = qlVar;
        this.b = runnable;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IInterface iInterface;
        int i = pu0.f473a;
        if (iBinder == null) {
            iInterface = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.omarea.vaddin.IAppConfigAidlInterface");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof qu0)) {
                ou0 ou0Var = new ou0();
                ou0Var.f447a = iBinder;
                iInterface = ou0Var;
            } else {
                iInterface = (qu0) queryLocalInterface;
            }
        }
        this.f783a.e = iInterface;
        this.b.run();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f783a.e = null;
    }
}
