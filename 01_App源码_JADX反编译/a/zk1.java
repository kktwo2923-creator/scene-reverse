package a;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes.dex */
public final class zk1 implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bl1 f771a;

    public zk1(bl1 bl1Var) {
        this.f771a = bl1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        bl1 bl1Var = this.f771a;
        al1 al1Var = (al1) message.obj;
        synchronized (bl1Var.f52a) {
            try {
                if (bl1Var.c != al1Var) {
                    if (bl1Var.d == al1Var) {
                    }
                }
                bl1Var.a(al1Var, 2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
