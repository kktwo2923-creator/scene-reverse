package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public final class vs0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f661a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;

    public /* synthetic */ vs0(List list, int i, int i2) {
        this.f661a = i2;
        this.b = list;
        this.c = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f661a;
        int i2 = this.c;
        List list = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String str = (String) obj;
                Integer valueOf = Integer.valueOf(list.contains(str) ? list.indexOf(str) : i2);
                String str2 = (String) obj2;
                if (list.contains(str2)) {
                    i2 = list.indexOf(str2);
                }
                return xk1.I(valueOf, Integer.valueOf(i2));
            default:
                String str3 = (String) obj;
                Integer valueOf2 = Integer.valueOf(list.contains(str3) ? list.indexOf(str3) : i2);
                String str4 = (String) obj2;
                if (list.contains(str4)) {
                    i2 = list.indexOf(str4);
                }
                return xk1.I(valueOf2, Integer.valueOf(i2));
        }
    }
}
