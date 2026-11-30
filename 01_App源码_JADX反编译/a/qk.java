package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class qk extends wb1 {
    public final Context f;
    public ArrayList g;
    public String h;
    public int i;
    public int j;
    public wr0 k;
    public final pp l;
    public final Drawable m;
    public final Drawable n;
    public final PackageManager o;
    public ArrayList p;
    public final SharedPreferences q;
    public final sd1 r;

    public qk(Context context) {
        ArrayList arrayList = new ArrayList();
        xk1.A(context, "context");
        this.f = context;
        this.g = arrayList;
        this.h = "";
        this.i = 4;
        this.j = 32;
        this.l = new pp(context, 256, 4, 0);
        Object obj = gz.f201a;
        this.m = ez.b(context, R.drawable.process_android);
        this.n = ez.b(context, R.drawable.process_linux);
        this.o = context.getPackageManager();
        this.q = context.getSharedPreferences("ProcessNameCache", 0);
        o();
        s();
        q30.K0(q30.b(za0.b), null, new nk(this, null), 3);
        xk1.z(Pattern.compile("u[0-9]+_.*"), "compile(pattern)");
        this.r = new sd1(".*\\..*");
    }

    public static final SpannableString p(qk qkVar, String str) {
        qkVar.getClass();
        SpannableString spannableString = new SpannableString(str);
        if (qkVar.h.length() != 0) {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String lowerCase2 = qkVar.h.toLowerCase(locale);
            xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            int j2 = am1.j2(lowerCase, lowerCase2, 0, false, 6);
            if (j2 >= 0) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, qkVar.h.length() + j2, 33);
            }
        }
        return spannableString;
    }

    @Override // a.wb1
    public final int c() {
        ArrayList arrayList = this.p;
        if (arrayList != null) {
            return arrayList.size();
        }
        xk1.C1("list");
        throw null;
    }

    @Override // a.wb1
    public final long d(int i) {
        if (this.p != null) {
            return ((ProcessInfo) r0.get(i)).pid;
        }
        xk1.C1("list");
        throw null;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        String str;
        ok okVar = (ok) vc1Var;
        ArrayList arrayList = this.p;
        Drawable drawable = null;
        if (arrayList == null) {
            xk1.C1("list");
            throw null;
        }
        Object obj = arrayList.get(i);
        xk1.z(obj, "list[position]");
        ProcessInfo processInfo = (ProcessInfo) obj;
        boolean g = xk1.g(processInfo.friendlyName, processInfo.name);
        TextView textView = okVar.v;
        TextView textView2 = okVar.w;
        qk qkVar = okVar.A;
        if (g) {
            String str2 = processInfo.friendlyName;
            xk1.z(str2, "processInfo.friendlyName");
            textView.setText(p(qkVar, str2));
            textView2.setVisibility(8);
            textView2.setText("");
        } else {
            String str3 = processInfo.friendlyName;
            xk1.z(str3, "processInfo.friendlyName");
            textView.setText(p(qkVar, str3));
            textView2.setVisibility(0);
            String str4 = processInfo.name;
            xk1.z(str4, "processInfo.name");
            textView2.setText(p(qkVar, str4));
        }
        okVar.x.setText(p(qkVar, String.valueOf(processInfo.pid)));
        okVar.z.setText(processInfo.getCpu() + "%");
        long j = processInfo.res;
        if (j > 8192) {
            str = dl1.d((int) (j / 1024), "MB");
        } else {
            str = j + "KB";
        }
        okVar.y.setText(str);
        if (qkVar.q(processInfo)) {
            try {
                pp ppVar = qkVar.l;
                String str5 = processInfo.name;
                xk1.z(str5, "item.name");
                drawable = ppVar.b2((String) ww.w2(am1.w2(str5, new String[]{":"}, 0, 6)));
            } catch (Exception unused) {
            }
            if (drawable == null) {
                drawable = qkVar.m;
            }
        } else {
            drawable = qkVar.n;
        }
        okVar.u.setImageDrawable(drawable);
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.list_item_process_item, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "view");
        return new ok(this, inflate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0040, code lost:
    
        if (r6.q.contains(r0) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(ProcessInfo processInfo) {
        String str;
        String str2 = processInfo.name;
        if (str2 != null && str2.length() > 0) {
            String str3 = processInfo.name;
            if (str3 == null) {
                str = "";
            } else if (am1.d2(str3, ":")) {
                String str4 = processInfo.name;
                xk1.z(str4, "processInfo.name");
                String str5 = processInfo.name;
                xk1.z(str5, "processInfo.name");
                str = str4.substring(0, am1.j2(str5, ":", 0, false, 6));
                xk1.z(str, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str = processInfo.name;
                xk1.z(str, "processInfo.name");
            }
        }
        String str6 = processInfo.command;
        xk1.z(str6, "processInfo.command");
        if (!am1.d2(str6, "app_process")) {
            return false;
        }
        String str7 = processInfo.name;
        xk1.z(str7, "processInfo.name");
        return this.r.c(str7);
    }

    public final void r() {
        String str;
        PackageManager packageManager = this.o;
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ProcessInfo processInfo = (ProcessInfo) it.next();
            xk1.z(processInfo, "item");
            if (q(processInfo)) {
                String str2 = processInfo.name;
                SharedPreferences sharedPreferences = this.q;
                if (sharedPreferences.contains(str2)) {
                    String str3 = processInfo.name;
                    processInfo.friendlyName = sharedPreferences.getString(str3, str3);
                } else {
                    String str4 = processInfo.name;
                    xk1.z(str4, "item.name");
                    if (am1.d2(str4, ":")) {
                        String str5 = processInfo.name;
                        xk1.z(str5, "item.name");
                        String str6 = processInfo.name;
                        xk1.z(str6, "item.name");
                        str = str5.substring(0, am1.j2(str6, ":", 0, false, 6));
                        xk1.z(str, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        str = processInfo.name;
                    }
                    try {
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                            xk1.z(applicationInfo, "pm.getApplicationInfo(name, 0)");
                            CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) loadLabel);
                            processInfo.friendlyName = sb.toString();
                        } catch (Exception unused) {
                            processInfo.friendlyName = str;
                        }
                    } finally {
                        sharedPreferences.edit().putString(processInfo.name, processInfo.friendlyName).apply();
                    }
                }
            } else {
                processInfo.friendlyName = processInfo.name;
            }
        }
    }

    public final void s() {
        String str = this.h;
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        boolean z = l.length() == 0;
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            ProcessInfo processInfo = (ProcessInfo) obj;
            if (!z) {
                String str2 = processInfo.friendlyName;
                xk1.z(str2, "item.friendlyName");
                Locale locale2 = Locale.ENGLISH;
                if (!am1.d2(dl1.l(locale2, "ENGLISH", str2, locale2, "this as java.lang.String).toLowerCase(locale)"), l)) {
                    String str3 = processInfo.name;
                    xk1.z(str3, "item.name");
                    String lowerCase = str3.toLowerCase(locale2);
                    xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (!am1.d2(lowerCase, l)) {
                        String str4 = processInfo.user;
                        xk1.z(str4, "item.user");
                        String lowerCase2 = str4.toLowerCase(locale2);
                        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                        if (!am1.d2(lowerCase2, l)) {
                            String str5 = processInfo.command;
                            xk1.z(str5, "item.command");
                            String lowerCase3 = str5.toLowerCase(locale2);
                            xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                            if (!am1.d2(lowerCase3, l)) {
                                String str6 = processInfo.cmdline;
                                xk1.z(str6, "item.cmdline");
                                String lowerCase4 = str6.toLowerCase(locale2);
                                xk1.z(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                                if (!am1.d2(lowerCase4, l) && !am1.d2(String.valueOf(processInfo.pid), l)) {
                                }
                            }
                        }
                    }
                }
            }
            int i = this.j;
            if (i != 1) {
                if (i != 4) {
                    if (i == 32 && !q(processInfo)) {
                    }
                } else if (!q(processInfo)) {
                }
            }
            arrayList2.add(obj);
        }
        this.p = new ArrayList(ww.L2(arrayList2, new l91(5, this)));
        f();
    }
}
