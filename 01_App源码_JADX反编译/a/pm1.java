package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class pm1 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ sm1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm1(sm1 sm1Var, int i) {
        super(0);
        this.d = i;
        this.e = sm1Var;
    }

    public final String a() {
        int i = this.d;
        sm1 sm1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                mz.j("/cache/force_compact.log");
                String str = sg0.f545a;
                return sg0.j(sm1Var.f551a, "addin/force_compact.sh", "addin/force_compact.sh");
            default:
                String str2 = sg0.f545a;
                return sg0.j(sm1Var.f551a, "addin/swap_control.sh", "addin/swap_control.sh");
        }
    }

    @Override // a.lr0
    public final Object b() {
        List list;
        int i = this.d;
        sm1 sm1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a();
            case 1:
                String str = sm1Var.f;
                xk1.A(str, "path");
                boolean z = true;
                if (!new File(str).exists()) {
                    f30 f30Var = f30.f142a;
                    String M = f30.M("path-basic-info", str, 10000L);
                    z = am1.z2(M, "dir") || am1.z2(M, "file");
                }
                return Boolean.valueOf(z);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return a();
            default:
                sm1Var.getClass();
                ArrayList c = sm1.c();
                ArrayList arrayList = new ArrayList();
                Iterator it = c.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (am1.d2((String) next, "zram")) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    String substring = str2.substring(am1.n2(str2, "/", 6));
                    xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                    Pattern compile = Pattern.compile(" +");
                    xk1.z(compile, "compile(pattern)");
                    am1.u2(0);
                    Matcher matcher = compile.matcher(substring);
                    if (matcher.find()) {
                        ArrayList arrayList3 = new ArrayList(10);
                        int i2 = 0;
                        do {
                            arrayList3.add(substring.subSequence(i2, matcher.start()).toString());
                            i2 = matcher.end();
                        } while (matcher.find());
                        arrayList3.add(substring.subSequence(i2, substring.length()).toString());
                        list = arrayList3;
                    } else {
                        list = xk1.D0(substring.toString());
                    }
                    arrayList2.add((String) ww.w2(am1.w2((CharSequence) ww.w2(list), new String[]{"\\"}, 0, 6)));
                }
                return (String[]) arrayList2.toArray(new String[0]);
        }
    }
}
