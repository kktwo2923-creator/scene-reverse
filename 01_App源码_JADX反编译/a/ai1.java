package a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ChargeStatSession;
import com.omarea.model.PowerStatSession;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActionPageOnline;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class ai1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ai1(ga1 ga1Var, int i, wr0 wr0Var, Context context, Handler handler) {
        this.c = 0;
        this.e = ga1Var;
        this.d = i;
        this.f = wr0Var;
        this.g = context;
        this.h = handler;
    }

    public /* synthetic */ ai1(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2) {
        this.c = i2;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.g = obj3;
        this.h = obj4;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        BufferedReader bufferedReader;
        String f1;
        int length;
        int i;
        boolean z;
        int i2 = 3;
        int i3 = this.c;
        jw0 jw0Var = null;
        int i4 = this.d;
        int i5 = 0;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (i3) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ga1 ga1Var = (ga1) obj4;
                wr0 wr0Var = (wr0) obj3;
                Context context = (Context) obj2;
                Handler handler = (Handler) obj;
                xk1.A(ga1Var, "this$0");
                xk1.A(context, "$context");
                xk1.A(handler, "$handler");
                try {
                    URLConnection openConnection = new URL("https://vtools.oss-cn-beijing.aliyuncs.com/vi/".concat(i4 == 10 ? "SceneN2.json" : "SceneN1.json")).openConnection();
                    openConnection.setConnectTimeout(15000);
                    openConnection.setReadTimeout(60000);
                    InputStream inputStream = openConnection.getInputStream();
                    xk1.z(inputStream, "connection.getInputStream()");
                    Reader inputStreamReader = new InputStreamReader(inputStream, gv.f197a);
                    bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                    try {
                        f1 = xk1.f1(bufferedReader);
                        length = f1.length() - 1;
                        i = 0;
                        z = false;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            xk1.D(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused) {
                }
                while (i <= length) {
                    boolean z2 = xk1.H(f1.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            jw0 jw0Var2 = new jw0(f1.subSequence(i, length + 1).toString());
                            xk1.D(bufferedReader, null);
                            jw0Var = jw0Var2;
                            if (jw0Var == null) {
                                if (wr0Var != null) {
                                    wr0Var.i(jw0Var);
                                }
                                if (jw0Var.f295a.containsKey("versionCode")) {
                                    try {
                                        i5 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                                    } catch (PackageManager.NameNotFoundException e) {
                                        e.printStackTrace();
                                    }
                                    if (i5 < jw0Var.d("versionCode")) {
                                        handler.post(new yc0(ga1Var, context, jw0Var, i2));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                jw0 jw0Var22 = new jw0(f1.subSequence(i, length + 1).toString());
                xk1.D(bufferedReader, null);
                jw0Var = jw0Var22;
                if (jw0Var == null) {
                }
            case 1:
                ActionPageOnline actionPageOnline = (ActionPageOnline) obj4;
                ed1 ed1Var = (ed1) obj3;
                fb0 fb0Var = (fb0) obj2;
                String str = (String) obj;
                int i6 = x2.k;
                xk1.A(actionPageOnline, "this$0");
                xk1.A(ed1Var, "$fileName");
                xk1.A(fb0Var, "$downloader");
                xk1.A(str, "$taskAliasId");
                ex0[] ex0VarArr = ActionPageOnline.p;
                ((TextView) actionPageOnline.d.a(ex0VarArr[0])).setText((CharSequence) ed1Var.c);
                ex0 ex0Var = ex0VarArr[2];
                gu1 gu1Var = actionPageOnline.f;
                ((ProgressBar) gu1Var.a(ex0Var)).setProgress(i4);
                ((ProgressBar) gu1Var.a(ex0VarArr[2])).setIndeterminate(false);
                actionPageOnline.setTitle(R.string.kr_download_downloading);
                fb0Var.c(str, i4);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ArrayList arrayList = (ArrayList) obj4;
                mk mkVar = (mk) obj3;
                Runnable runnable = (Runnable) obj2;
                l60 l60Var = (l60) obj;
                xk1.A(arrayList, "$targets");
                xk1.A(mkVar, "$this_run");
                xk1.A(runnable, "$exitDelete");
                xk1.A(l60Var, "this$0");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    l60Var.s0.o(((PowerStatSession) it.next()).session);
                }
                q30.K0(q30.b(za0.b), null, new lk(2, null), 3);
                Object[] array = arrayList.toArray();
                xk1.z(array, "items.toArray()");
                int length2 = array.length;
                while (i5 < length2) {
                    Object obj5 = array[i5];
                    ArrayList arrayList2 = mkVar.g;
                    if (ww.v2(arrayList2, obj5)) {
                        xk1.i(arrayList2);
                        arrayList2.remove(obj5);
                    }
                    if (ww.v2(mkVar.j, obj5)) {
                        ArrayList arrayList3 = mkVar.j;
                        xk1.i(arrayList3);
                        arrayList3.remove(obj5);
                    }
                    i5++;
                }
                mkVar.f();
                mkVar.p(i4);
                runnable.run();
                return;
            default:
                ArrayList arrayList4 = (ArrayList) obj4;
                fj fjVar = (fj) obj3;
                Runnable runnable2 = (Runnable) obj2;
                l60 l60Var2 = (l60) obj;
                xk1.A(arrayList4, "$targets");
                xk1.A(fjVar, "$this_run");
                xk1.A(runnable2, "$exitDelete");
                xk1.A(l60Var2, "this$0");
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    l60Var2.s0.o(((ChargeStatSession) it2.next()).session);
                }
                q30.K0(q30.b(za0.b), null, new ej(2, null), 3);
                Object[] array2 = arrayList4.toArray();
                xk1.z(array2, "items.toArray()");
                int length3 = array2.length;
                while (i5 < length3) {
                    Object obj6 = array2[i5];
                    ArrayList arrayList5 = fjVar.g;
                    if (ww.v2(arrayList5, obj6)) {
                        xk1.i(arrayList5);
                        arrayList5.remove(obj6);
                    }
                    if (ww.v2(fjVar.j, obj6)) {
                        ArrayList arrayList6 = fjVar.j;
                        xk1.i(arrayList6);
                        arrayList6.remove(obj6);
                    }
                    i5++;
                }
                fjVar.f();
                fjVar.p(i4);
                runnable2.run();
                return;
        }
    }
}
