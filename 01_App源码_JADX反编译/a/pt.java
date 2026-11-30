package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class pt extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ kd0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pt(kd0 kd0Var, int i) {
        super(0);
        this.d = i;
        this.e = kd0Var;
    }

    public final Boolean a() {
        int i = this.d;
        kd0 kd0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((rt) kd0Var.c).getClass();
                return Boolean.valueOf(mz.H());
            default:
                ((rt) kd0Var.c).getClass();
                return Boolean.valueOf(mz.I());
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.d) {
        }
        return a();
    }
}
