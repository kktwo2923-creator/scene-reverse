package a;

/* loaded from: classes.dex */
public final class ui0 extends om1 implements as0 {
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ wi0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui0(wi0 wi0Var, kz kzVar) {
        super(2, kzVar);
        this.i = wi0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        ui0 ui0Var = new ui0(this.i, kzVar);
        ui0Var.h = obj;
        return ui0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004e -> B:7:0x002f). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        l00 l00Var;
        ui0 ui0Var;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            l00Var = (l00) this.h;
        } else if (i == 1) {
            l00 l00Var2 = (l00) this.h;
            xk1.B1(obj);
            l00Var = l00Var2;
            ui0Var = this;
            long j = ui0Var.i.o;
            ui0Var.h = l00Var;
            ui0Var.g = 2;
            if (q30.I(j, ui0Var) == m00Var) {
                return m00Var;
            }
            if (q30.z0(l00Var)) {
                ui0Var.h = l00Var;
                ui0Var.g = 1;
                if (wi0.a(ui0Var.i, ui0Var) == m00Var) {
                    return m00Var;
                }
                long j2 = ui0Var.i.o;
                ui0Var.h = l00Var;
                ui0Var.g = 2;
                if (q30.I(j2, ui0Var) == m00Var) {
                }
                if (q30.z0(l00Var)) {
                    return ur1.f627a;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l00 l00Var3 = (l00) this.h;
            xk1.B1(obj);
            l00Var = l00Var3;
        }
        ui0Var = this;
        if (q30.z0(l00Var)) {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ui0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
