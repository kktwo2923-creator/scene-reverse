package a;

/* loaded from: classes.dex */
public final class q extends xk1 {
    @Override // a.xk1
    public void V0(r rVar, r rVar2) {
        rVar.b = rVar2;
    }

    @Override // a.xk1
    public void W0(r rVar, Thread thread) {
        rVar.f503a = thread;
    }

    @Override // a.xk1
    public boolean t(s sVar, o oVar) {
        o oVar2 = o.b;
        synchronized (sVar) {
            try {
                if (sVar.b != oVar) {
                    return false;
                }
                sVar.b = oVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a.xk1
    public boolean u(s sVar, Object obj, Object obj2) {
        synchronized (sVar) {
            try {
                if (sVar.f532a != obj) {
                    return false;
                }
                sVar.f532a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a.xk1
    public boolean v(s sVar, r rVar, r rVar2) {
        synchronized (sVar) {
            try {
                if (sVar.c != rVar) {
                    return false;
                }
                sVar.c = rVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
