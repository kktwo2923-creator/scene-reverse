package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class uk extends BaseAdapter {
    public static final /* synthetic */ int o = 0;
    public final Context c;
    public ArrayList d;
    public final String e;
    public final int f;
    public int g;
    public final pp h;
    public final Drawable i;
    public final Drawable j;
    public final PackageManager k;
    public ArrayList l;
    public final SharedPreferences m;
    public final sd1 n;

    public uk(Context context) {
        ArrayList arrayList = new ArrayList();
        this.c = context;
        this.d = arrayList;
        this.e = "";
        this.f = 4;
        this.g = 32;
        this.h = new pp(context, 100, 48);
        Object obj = gz.f201a;
        this.i = ez.b(context, R.drawable.process_android);
        this.j = ez.b(context, R.drawable.process_linux);
        this.k = context.getPackageManager();
        this.l = new ArrayList();
        this.m = context.getSharedPreferences("ProcessNameCache", 0);
        c();
        q30.K0(q30.b(za0.b), null, new rk(this, null), 3);
        this.n = new sd1(".*\\..*");
    }

    public static String d(ProcessInfo processInfo) {
        String str = processInfo.name;
        if (str == null) {
            return "";
        }
        if (!am1.d2(str, ":")) {
            String str2 = processInfo.name;
            xk1.z(str2, "processInfo.name");
            return str2;
        }
        String str3 = processInfo.name;
        xk1.z(str3, "processInfo.name");
        String str4 = processInfo.name;
        xk1.z(str4, "processInfo.name");
        String substring = str3.substring(0, am1.j2(str4, ":", 0, false, 6));
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r2.m.contains(d(r3)) == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(ProcessInfo processInfo) {
        String str = processInfo.name;
        if (str != null && str.length() > 0) {
        }
        String str2 = processInfo.command;
        xk1.z(str2, "processInfo.command");
        if (am1.d2(str2, "app_process")) {
            String str3 = processInfo.name;
            xk1.z(str3, "processInfo.name");
            if (this.n.c(str3)) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        PackageManager packageManager = this.k;
        Iterator it = this.d.iterator();
        SharedPreferences.Editor editor = null;
        while (it.hasNext()) {
            ProcessInfo processInfo = (ProcessInfo) it.next();
            xk1.z(processInfo, "item");
            if (a(processInfo)) {
                String d = d(processInfo);
                String str = processInfo.name;
                SharedPreferences sharedPreferences = this.m;
                String string = sharedPreferences.getString(str, null);
                if (string == null) {
                    string = sharedPreferences.getString(d, null);
                }
                if (string != null) {
                    processInfo.friendlyName = string;
                } else {
                    try {
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(d, 0);
                        xk1.z(applicationInfo, "pm.getApplicationInfo(key, 0)");
                        CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) loadLabel);
                        processInfo.friendlyName = sb.toString();
                    } catch (Exception unused) {
                        processInfo.friendlyName = d;
                    }
                    if (editor == null) {
                        editor = sharedPreferences.edit();
                    }
                    editor.putString(processInfo.name, processInfo.friendlyName);
                    if (d.length() > 0) {
                        editor.putString(d, processInfo.friendlyName);
                    }
                }
            } else {
                processInfo.friendlyName = processInfo.name;
            }
        }
        if (editor != null) {
            editor.apply();
        }
    }

    public final void c() {
        int i;
        String str;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            ProcessInfo processInfo = (ProcessInfo) obj;
            int i2 = this.g;
            if (i2 == 1 || i2 != 32 || a(processInfo)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList3.iterator();
        while (true) {
            i = 6;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ProcessInfo processInfo2 = (ProcessInfo) next;
            String str2 = processInfo2.name;
            xk1.z(str2, "it.name");
            if (am1.d2(str2, ":") && a(processInfo2)) {
                String str3 = processInfo2.name;
                xk1.z(str3, "it.name");
                String str4 = processInfo2.name;
                xk1.z(str4, "it.name");
                str = str3.substring(0, am1.j2(str4, ":", 0, false, 6));
                xk1.z(str, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str = processInfo2.name;
            }
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(str, obj2);
            }
            ((List) obj2).add(next);
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ProcessInfo processInfo3 = (ProcessInfo) ww.w2((List) entry.getValue());
            Iterator it2 = ((Iterable) entry.getValue()).iterator();
            float f = 0.0f;
            while (it2.hasNext()) {
                f += ((ProcessInfo) it2.next()).cpu;
            }
            processInfo3.cpu = f;
            arrayList4.add(processInfo3);
        }
        List L2 = ww.L2(arrayList4, new l91(i, this));
        if (L2.size() > 30) {
            L2 = L2.subList(0, 30);
        }
        this.l = new ArrayList(L2);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.l.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Object obj = this.l.get(i);
        xk1.z(obj, "list[position]");
        return (ProcessInfo) obj;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return ((ProcessInfo) this.l.get(i)).pid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        sk skVar;
        xk1.A(viewGroup, "parent");
        Drawable drawable = null;
        if (view == null) {
            view = View.inflate(this.c, R.layout.list_item_process_small, null);
            xk1.z(view, "inflate(context, R.layou…item_process_small, null)");
            skVar = new sk(view);
            view.setTag(skVar);
        } else {
            Object tag = view.getTag();
            xk1.y(tag, "null cannot be cast to non-null type com.omarea.ui.procs.AdapterProcessMini.ProcessHolder");
            skVar = (sk) tag;
        }
        Object obj = this.l.get(i);
        xk1.z(obj, "list[position]");
        ProcessInfo processInfo = (ProcessInfo) obj;
        String str = processInfo.friendlyName;
        xk1.z(str, "processInfo.friendlyName");
        String str2 = this.e;
        if (str2.length() != 0 && str.length() != 0) {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String lowerCase2 = str2.toLowerCase(locale);
            xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            int j2 = am1.j2(lowerCase, lowerCase2, 0, false, 6);
            if (j2 >= 0) {
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, str2.length() + j2, 33);
                str = spannableString;
            }
        }
        skVar.b.setText(str);
        skVar.c.setText(dl1.m(new Object[]{Float.valueOf(processInfo.cpu)}, 1, "%.1f%%", "format(format, *args)"));
        String d = a(processInfo) ? d(processInfo) : ":linux";
        ImageView imageView = skVar.f548a;
        if (!xk1.g(imageView.getTag(R.id.ProcessIcon), d)) {
            imageView.setTag(R.id.ProcessIcon, d);
            if (xk1.g(d, ":linux")) {
                drawable = this.j;
            } else {
                try {
                    drawable = this.h.b2(d);
                } catch (Exception unused) {
                }
                if (drawable == null) {
                    drawable = this.i;
                }
            }
            imageView.setImageDrawable(drawable);
        }
        return view;
    }
}
