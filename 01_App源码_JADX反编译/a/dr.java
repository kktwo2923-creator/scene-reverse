package a;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class dr extends pw0 {
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(dr.class, Object.class, "_disposer");
    private volatile Object _disposer;
    public final fu g;
    public cb0 h;
    public final /* synthetic */ fr i;

    public dr(fr frVar, gu guVar) {
        this.i = frVar;
        this.g = guVar;
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        o((Throwable) obj);
        return ur1.f627a;
    }

    @Override // a.pw0
    public final void o(Throwable th) {
        up1 up1Var;
        fu fuVar = this.g;
        if (th == null) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fr.b;
            fr frVar = this.i;
            if (atomicIntegerFieldUpdater.decrementAndGet(frVar) == 0) {
                s40[] s40VarArr = frVar.f161a;
                ArrayList arrayList = new ArrayList(s40VarArr.length);
                for (s40 s40Var : s40VarArr) {
                    arrayList.add(s40Var.e());
                }
                ((gu) fuVar).j(arrayList);
                return;
            }
            return;
        }
        gu guVar = (gu) fuVar;
        guVar.getClass();
        ix ixVar = new ix(th, false);
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gu.i;
            Object obj = atomicReferenceFieldUpdater.get(guVar);
            boolean z = obj instanceof f51;
            up1Var = xk1.b;
            if (!z) {
                boolean z2 = obj instanceof gx;
                up1Var = null;
                break;
            }
            Object y = gu.y((f51) obj, ixVar, guVar.e, null);
            while (!atomicReferenceFieldUpdater.compareAndSet(guVar, obj, y)) {
                if (atomicReferenceFieldUpdater.get(guVar) != obj) {
                    break;
                }
            }
            if (!guVar.s()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = gu.j;
                cb0 cb0Var = (cb0) atomicReferenceFieldUpdater2.get(guVar);
                if (cb0Var != null) {
                    cb0Var.c();
                    atomicReferenceFieldUpdater2.set(guVar, e51.c);
                }
            }
        }
        if (up1Var != null) {
            guVar.m(guVar.e);
            er erVar = (er) j.get(this);
            if (erVar != null) {
                erVar.c();
            }
        }
    }
}
