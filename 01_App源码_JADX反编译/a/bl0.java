package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.ProcessInfo;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class bl0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51a;

    public /* synthetic */ bl0(int i) {
        this.f51a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        Integer valueOf;
        switch (this.f51a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b = bArr[i2];
                    byte b2 = bArr2[i2];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 1:
                AppInfo appInfo = (AppInfo) obj;
                AppInfo appInfo2 = (AppInfo) obj2;
                int i3 = uh.h;
                String obj3 = appInfo.stateTags.toString();
                String obj4 = appInfo2.stateTags.toString();
                if (obj3.compareTo(obj4) < 0) {
                    return -1;
                }
                if (obj3.compareTo(obj4) <= 0) {
                    String str = appInfo.getPackageName().toString();
                    String str2 = appInfo2.getPackageName().toString();
                    if (str.compareTo(str2) < 0) {
                        return -1;
                    }
                    if (str.compareTo(str2) <= 0) {
                        return 0;
                    }
                }
                return 1;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                AppInfo appInfo3 = (AppInfo) obj;
                AppInfo appInfo4 = (AppInfo) obj2;
                int i4 = qi.j;
                String obj5 = appInfo3.stateTags.toString();
                String obj6 = appInfo4.stateTags.toString();
                if (obj5.compareTo(obj6) < 0) {
                    return -1;
                }
                if (obj5.compareTo(obj6) <= 0) {
                    String str3 = appInfo3.getPackageName().toString();
                    String str4 = appInfo4.getPackageName().toString();
                    if (str3.compareTo(str4) < 0) {
                        return -1;
                    }
                    if (str3.compareTo(str4) <= 0) {
                        return 0;
                    }
                }
                return 1;
            case 3:
                ja1 ja1Var = (ja1) obj;
                ja1 ja1Var2 = (ja1) obj2;
                int compare = Float.compare(ja1Var2.c, ja1Var.c);
                return compare != 0 ? compare : ja1Var.f275a.compareTo(ja1Var2.f275a);
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ja1 ja1Var3 = (ja1) obj;
                ja1 ja1Var4 = (ja1) obj2;
                long j = ja1Var4.d;
                long j2 = ja1Var3.d;
                i = j >= j2 ? j == j2 ? 0 : 1 : -1;
                return i != 0 ? i : ja1Var3.f275a.compareTo(ja1Var4.f275a);
            case 5:
                ja1 ja1Var5 = (ja1) obj;
                ja1 ja1Var6 = (ja1) obj2;
                Iterator it = ja1Var5.b.iterator();
                Integer num = null;
                if (it.hasNext()) {
                    valueOf = Integer.valueOf(((ProcessInfo) it.next()).pid);
                    while (it.hasNext()) {
                        Integer valueOf2 = Integer.valueOf(((ProcessInfo) it.next()).pid);
                        if (valueOf.compareTo(valueOf2) < 0) {
                            valueOf = valueOf2;
                        }
                    }
                } else {
                    valueOf = null;
                }
                int intValue = valueOf != null ? valueOf.intValue() : 0;
                Iterator it2 = ja1Var6.b.iterator();
                if (it2.hasNext()) {
                    num = Integer.valueOf(((ProcessInfo) it2.next()).pid);
                    while (it2.hasNext()) {
                        Integer valueOf3 = Integer.valueOf(((ProcessInfo) it2.next()).pid);
                        if (num.compareTo(valueOf3) < 0) {
                            num = valueOf3;
                        }
                    }
                }
                int H = xk1.H(num != null ? num.intValue() : 0, intValue);
                return H != 0 ? H : ja1Var5.f275a.compareTo(ja1Var6.f275a);
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ja1 ja1Var7 = (ja1) obj;
                ja1 ja1Var8 = (ja1) obj2;
                HashMap hashMap = ia1.f;
                int H2 = xk1.H(mz.W(ja1Var7.f275a), mz.W(ja1Var8.f275a));
                return H2 != 0 ? H2 : ja1Var7.f275a.compareTo(ja1Var8.f275a);
            case 7:
                return ((ja1) obj).f275a.compareTo(((ja1) obj2).f275a);
            case 8:
                ProcessInfo processInfo = (ProcessInfo) obj;
                ProcessInfo processInfo2 = (ProcessInfo) obj2;
                int compare2 = Float.compare(processInfo2.getCpu(), processInfo.getCpu());
                return compare2 != 0 ? compare2 : xk1.H(processInfo.pid, processInfo2.pid);
            case 9:
                ProcessInfo processInfo3 = (ProcessInfo) obj;
                ProcessInfo processInfo4 = (ProcessInfo) obj2;
                long j3 = processInfo4.res;
                long j4 = processInfo3.res;
                i = j3 >= j4 ? j3 == j4 ? 0 : 1 : -1;
                return i != 0 ? i : xk1.H(processInfo3.pid, processInfo4.pid);
            case 10:
                return xk1.H(((ProcessInfo) obj2).pid, ((ProcessInfo) obj).pid);
            case 11:
                ProcessInfo processInfo5 = (ProcessInfo) obj;
                ProcessInfo processInfo6 = (ProcessInfo) obj2;
                HashMap hashMap2 = ia1.f;
                int H3 = xk1.H(mz.W(processInfo5.user), mz.W(processInfo6.user));
                return H3 != 0 ? H3 : xk1.H(processInfo5.pid, processInfo6.pid);
            default:
                return xk1.H(((ProcessInfo) obj).pid, ((ProcessInfo) obj2).pid);
        }
    }
}
