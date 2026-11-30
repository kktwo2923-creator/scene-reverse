package a;

import android.os.Build;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ig1 extends tx0 implements lr0 {
    public static final ig1 e = new ig1(0);
    public static final ig1 f = new ig1(1);
    public static final ig1 g = new ig1(2);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ig1(int i) {
        super(0);
        this.d = i;
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String str = Build.MODEL;
                xk1.z(str, "MODEL");
                Pattern compile = Pattern.compile(" +");
                xk1.z(compile, "compile(pattern)");
                String replaceAll = compile.matcher(str).replaceAll("");
                xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
                Locale locale = Locale.ENGLISH;
                return dl1.l(locale, "ENGLISH", replaceAll, locale, "this as java.lang.String).toLowerCase(locale)");
            case 1:
                fq fqVar = Scene.e;
                return nv1.u().getSharedPreferences("global", 0);
            default:
                return new i30();
        }
    }
}
