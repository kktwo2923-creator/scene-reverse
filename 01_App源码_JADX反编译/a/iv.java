package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class iv extends tx0 implements lr0 {
    public static final iv e = new iv(0);
    public static final iv f = new iv(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iv(int i) {
        super(0);
        this.d = i;
    }

    public final Integer a() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fq fqVar = Scene.e;
                return Integer.valueOf(nv1.u().getColor(R.color.chartDarkBlue));
            case 1:
                fq fqVar2 = Scene.e;
                return Integer.valueOf(nv1.u().getColor(R.color.chartLightBlue));
            default:
                fq fqVar3 = Scene.e;
                return Integer.valueOf(nv1.u().getColor(R.color.chartLightBlue2));
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.d) {
        }
        return a();
    }
}
