package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class ow0 extends uw0 {
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow0(lw0 lw0Var) {
        super(true);
        boolean z = true;
        F(lw0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = uw0.d;
        uv uvVar = (uv) atomicReferenceFieldUpdater.get(this);
        vv vvVar = uvVar instanceof vv ? (vv) uvVar : null;
        if (vvVar != null) {
            uw0 n = vvVar.n();
            while (!n.z()) {
                uv uvVar2 = (uv) atomicReferenceFieldUpdater.get(n);
                vv vvVar2 = uvVar2 instanceof vv ? (vv) uvVar2 : null;
                if (vvVar2 != null) {
                    n = vvVar2.n();
                }
            }
            this.e = z;
        }
        z = false;
        this.e = z;
    }

    @Override // a.uw0
    public final boolean A() {
        return true;
    }

    @Override // a.uw0
    public final boolean z() {
        return this.e;
    }
}
