package a;

import com.omarea.ui.fw.FloatMonitorRender;

/* loaded from: classes.dex */
public final class ri0 extends om1 implements as0 {
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ FloatMonitorRender i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri0(FloatMonitorRender floatMonitorRender, long j, kz kzVar) {
        super(2, kzVar);
        this.i = floatMonitorRender;
        this.j = j;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        ri0 ri0Var = new ri0(this.i, this.j, kzVar);
        ri0Var.h = obj;
        return ri0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004b -> B:7:0x002e). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        l00 l00Var;
        ri0 ri0Var;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            l00Var = (l00) this.h;
        } else if (i == 1) {
            l00Var = (l00) this.h;
            try {
                xk1.B1(obj);
            } catch (Exception unused) {
            }
            ri0Var = this;
            ri0Var.h = l00Var;
            ri0Var.g = 2;
            if (q30.I(ri0Var.j, ri0Var) == m00Var) {
                return m00Var;
            }
            if (q30.z0(l00Var)) {
                FloatMonitorRender floatMonitorRender = ri0Var.i;
                ri0Var.h = l00Var;
                ri0Var.g = 1;
                if (FloatMonitorRender.c(floatMonitorRender, ri0Var) == m00Var) {
                    return m00Var;
                }
                ri0Var.h = l00Var;
                ri0Var.g = 2;
                if (q30.I(ri0Var.j, ri0Var) == m00Var) {
                }
                if (q30.z0(l00Var)) {
                    return ur1.f627a;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l00Var = (l00) this.h;
            xk1.B1(obj);
        }
        ri0Var = this;
        if (q30.z0(l00Var)) {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ri0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
