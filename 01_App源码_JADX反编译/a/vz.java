package a;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.PowerStatAVG;
import com.omarea.model.PowerStatSession;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class vz implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f667a;

    public /* synthetic */ vz(int i) {
        this.f667a = i;
    }

    public final int a(View view, View view2) {
        switch (this.f667a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                WeakHashMap weakHashMap = qt1.f501a;
                float m = et1.m(view);
                float m2 = et1.m(view2);
                if (m > m2) {
                    return -1;
                }
                return m < m2 ? 1 : 0;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                su1 su1Var = (su1) view.getLayoutParams();
                su1 su1Var2 = (su1) view2.getLayoutParams();
                boolean z = su1Var.f560a;
                return z != su1Var2.f560a ? z ? 1 : -1 : su1Var.e - su1Var2.e;
            default:
                return view.getTop() - view2.getTop();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x028d, code lost:
    
        if (r0 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0299, code lost:
    
        if (r0 != false) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.f667a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a((View) obj, (View) obj2);
            case 1:
                return ((qa0) obj).f483a - ((qa0) obj2).f483a;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ys0 ys0Var = (ys0) obj;
                ys0 ys0Var2 = (ys0) obj2;
                RecyclerView recyclerView = ys0Var.d;
                if ((recyclerView == null) == (ys0Var2.d == null)) {
                    boolean z = ys0Var.f749a;
                    if (z == ys0Var2.f749a) {
                        int i = ys0Var2.b - ys0Var.b;
                        if (i != 0) {
                            return i;
                        }
                        int i2 = ys0Var.c - ys0Var2.c;
                        if (i2 != 0) {
                            return i2;
                        }
                        return 0;
                    }
                }
                break;
            case 3:
                return ((ru1) obj).b - ((ru1) obj2).b;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return a((View) obj, (View) obj2);
            case 5:
                return a((View) obj, (View) obj2);
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return xk1.I(Boolean.valueOf(!((wh) obj).getSelected()), Boolean.valueOf(!((wh) obj2).getSelected()));
            case 7:
                return xk1.I(Integer.valueOf(!xk1.g(((im) obj).b, "master") ? 1 : 0), Integer.valueOf(!xk1.g(((im) obj2).b, "master") ? 1 : 0));
            case 8:
                return xk1.I(((h30) obj).c, ((h30) obj2).c);
            case 9:
                return xk1.I(Double.valueOf(-((fp1) obj).d), Double.valueOf(-((fp1) obj2).d));
            case 10:
                return xk1.I(Long.valueOf(((br1) obj2).a()), Long.valueOf(((br1) obj).a()));
            case 11:
                File file = (File) obj;
                xk1.x(file);
                Integer num = file.isDirectory() ? 0 : r0;
                File file2 = (File) obj2;
                xk1.x(file2);
                return xk1.I(num, file2.isDirectory() ? 0 : 1);
            case 12:
                return xk1.I(Boolean.valueOf(!((ff1) obj).f154a), Boolean.valueOf(!((ff1) obj2).f154a));
            case 13:
                return xk1.I(Boolean.valueOf(!((ff1) obj).f154a), Boolean.valueOf(!((ff1) obj2).f154a));
            case 14:
                return xk1.I(Long.valueOf(((ff1) obj2).h), Long.valueOf(((ff1) obj).h));
            case 15:
                return xk1.I(Long.valueOf(((ff1) obj2).d), Long.valueOf(((ff1) obj).d));
            case 16:
                return xk1.I(Double.valueOf(-((fp1) obj).c), Double.valueOf(-((fp1) obj2).c));
            case 17:
                return xk1.I(Double.valueOf(-((fp1) obj).c), Double.valueOf(-((fp1) obj2).c));
            case 18:
                return xk1.I(Double.valueOf(r7.count * ((PowerStatAVG) obj).power), Double.valueOf(r8.count * ((PowerStatAVG) obj2).power));
            case 19:
                return xk1.I(Double.valueOf(((PowerStatAVG) obj).power), Double.valueOf(((PowerStatAVG) obj2).power));
            case 20:
                return xk1.I(Integer.valueOf(((PowerStatAVG) obj).current), Integer.valueOf(((PowerStatAVG) obj2).current));
            case 21:
                return xk1.I(((AppInfo) obj).getPackageName(), ((AppInfo) obj2).getPackageName());
            case 22:
                return xk1.I(((AppInfo) obj).getPackageName(), ((AppInfo) obj2).getPackageName());
            case 23:
                String str = ((ff1) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                String lowerCase2 = ((ff1) obj2).b.toLowerCase(locale);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                return xk1.I(lowerCase, lowerCase2);
            case 24:
                c41 c41Var = (c41) obj;
                int downloads = c41Var.getDownloads();
                String source = c41Var.getSource();
                if (xk1.g(source, "official")) {
                    downloads += 100;
                } else if (xk1.g(source, "share")) {
                    downloads += 50;
                }
                Integer valueOf = Integer.valueOf(-downloads);
                c41 c41Var2 = (c41) obj2;
                int downloads2 = c41Var2.getDownloads();
                String source2 = c41Var2.getSource();
                if (xk1.g(source2, "official")) {
                    downloads2 += 100;
                } else if (xk1.g(source2, "share")) {
                    downloads2 += 50;
                }
                return xk1.I(valueOf, Integer.valueOf(-downloads2));
            case 25:
                return xk1.I(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(((Number) obj2).intValue()));
            case 26:
                return xk1.I(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(((Number) obj2).intValue()));
            case 27:
                return xk1.I(Double.valueOf(-((fp1) obj).c), Double.valueOf(-((fp1) obj2).c));
            default:
                return xk1.I(Integer.valueOf(((PowerStatSession) obj2).session), Integer.valueOf(((PowerStatSession) obj).session));
        }
    }
}
