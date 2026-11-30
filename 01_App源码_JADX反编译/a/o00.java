package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class o00 extends tx0 implements lr0 {
    public static final o00 e = new o00(0);
    public static final o00 f = new o00(1);
    public static final o00 g = new o00(2);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o00(int i) {
        super(0);
        this.d = i;
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return Boolean.valueOf(sq.Z1(new String[]{"canoe", "sun", "pineapple", "kalama", "cape", "ukee", "waipio", "cliffs", "tuna", "mt6993", "mt6991", "mt6989", "mt6985", "mt6983", "mt6899", "mt6897", "mt6895", "mt6893", "mt6891"}, mz.w()));
            case 1:
                fq fqVar = Scene.e;
                return nv1.u().getSharedPreferences("folder_favorite", 0);
            default:
                lx0 lx0Var = lx0.f363a;
                return lx0.d("/proc/mz_info/model_name");
        }
    }
}
