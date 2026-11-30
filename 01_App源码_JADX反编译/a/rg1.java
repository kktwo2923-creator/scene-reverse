package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class rg1 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ sg1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg1(sg1 sg1Var, int i) {
        super(0);
        this.d = i;
        this.e = sg1Var;
    }

    public final Integer a() {
        int i = this.d;
        sg1 sg1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.colorAccent));
            case 1:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.colorPrimary));
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.colorSecondary));
            case 3:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.color_load_full));
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.color_load_high));
            case 5:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.color_load_low));
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.color_load_mid));
            case 7:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.color_load_none));
            default:
                return Integer.valueOf(sg1Var.getResources().getColor(R.color.color_load_very_high));
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.d) {
        }
        return a();
    }
}
