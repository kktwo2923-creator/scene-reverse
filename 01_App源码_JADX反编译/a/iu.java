package a;

/* loaded from: classes.dex */
public final class iu {

    /* renamed from: a, reason: collision with root package name */
    public boolean f259a;
    public hu b;
    public boolean c;

    public final void a() {
        synchronized (this) {
            try {
                if (this.f259a) {
                    return;
                }
                this.f259a = true;
                this.c = true;
                hu huVar = this.b;
                if (huVar != null) {
                    try {
                        huVar.d();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.c = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (this) {
                    this.c = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(hu huVar) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.b == huVar) {
                return;
            }
            this.b = huVar;
            if (this.f259a) {
                huVar.d();
            }
        }
    }
}
