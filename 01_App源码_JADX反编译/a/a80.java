package a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFilesTreemap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a80 {

    /* renamed from: a, reason: collision with root package name */
    public final pm f17a;
    public final lr0 b;
    public final wr0 c;
    public as0 d;
    public as0 e;
    public lr0 f;
    public final sd1 g;

    public a80(p5 p5Var, lr0 lr0Var, k20 k20Var) {
        xk1.A(p5Var, "activity");
        this.f17a = p5Var;
        this.b = lr0Var;
        this.c = k20Var;
        this.g = new sd1(".*[\\\\/:*?\"<>|].*");
    }

    public static final Object a(a80 a80Var, List list, String str, kz kzVar) {
        a80Var.getClass();
        gu guVar = new gu(xk1.A0(kzVar));
        guVar.p();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String f = wk1.f(str, "/", new File(str2).getName());
            if (!mz.J(f)) {
                arrayList2.add(new y61(str2, f));
            } else if (mz.J(str2)) {
                arrayList.add(new y61(str2, f));
            } else {
                arrayList3.add(str2);
            }
        }
        guVar.j(new f70(arrayList, arrayList2, arrayList3));
        return guVar.o();
    }

    public static final Object b(a80 a80Var, kz kzVar) {
        a80Var.getClass();
        gu guVar = new gu(xk1.A0(kzVar));
        guVar.p();
        pm pmVar = a80Var.f17a;
        View inflate = LayoutInflater.from(pmVar).inflate(R.layout.dialog_file_copy_mode, (ViewGroup) null);
        int i = w80.f674a;
        xk1.z(inflate, "view");
        u80 m = nv1.m(pmVar, inflate, true);
        m.b(false);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.file_space_check);
        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.file_parallel);
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new h1(m, guVar));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new hp(m, guVar, switchOptionItemView, switchOptionItemView2));
        return guVar.o();
    }

    public final boolean c(ff1 ff1Var, String str) {
        String F2 = am1.F2(ff1Var.c, '/');
        String F22 = am1.F2(str, '/');
        if (!xk1.g(F22, F2)) {
            if (!am1.z2(F22, F2 + "/")) {
                return true;
            }
        }
        fq fqVar = Scene.e;
        dl1.o(this.f17a, R.string.fs_dest_invalid, "activity.getString(R.string.fs_dest_invalid)", 0);
        return false;
    }

    public final void d(String str) {
        pm pmVar = this.f17a;
        Object systemService = pmVar.getSystemService("clipboard");
        xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, str));
        fq fqVar = Scene.e;
        nv1.Y(pmVar.getString(R.string.apps_op_copied) + str, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final ff1 ff1Var) {
        View findViewById;
        String lowerCase;
        xk1.A(ff1Var, "file");
        final int i = 0;
        int size = am1.w2(ff1Var.c, new String[]{"/"}, 0, 6).size();
        pm pmVar = this.f17a;
        View inflate = LayoutInflater.from(pmVar).inflate(R.layout.dialog_file_options, (ViewGroup) null);
        int i2 = w80.f674a;
        xk1.z(inflate, "view");
        final int i3 = 1;
        final u80 m = nv1.m(pmVar, inflate, true);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_title);
        textView.setText(ff1Var.c);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: a.d70
            public final /* synthetic */ a80 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i;
                ff1 ff1Var2 = ff1Var;
                a80 a80Var = this.d;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        a80Var.d(ff1Var2.b);
                        break;
                    default:
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        pm pmVar2 = a80Var.f17a;
                        Intent intent = new Intent(pmVar2, (Class<?>) ActivityFilesTreemap.class);
                        intent.putExtra("dir", ff1Var2.c);
                        pmVar2.startActivity(intent);
                        break;
                }
            }
        });
        final int i4 = 4;
        textView.setOnLongClickListener(new qj(this, i4, ff1Var));
        CompoundButton compoundButton = (CompoundButton) inflate.findViewById(R.id.file_star);
        boolean z = ff1Var.f154a;
        if (z) {
            compoundButton.setVisibility(0);
            ym1 ym1Var = zk0.f770a;
            String str = ff1Var.c;
            xk1.A(str, "path");
            compoundButton.setChecked(zk0.b().contains(str));
            compoundButton.setOnClickListener(new vh(compoundButton, ff1Var, this, 19));
        } else {
            compoundButton.setVisibility(8);
        }
        View findViewById2 = inflate.findViewById(R.id.file_share);
        if (!z) {
            String str2 = ff1Var.c;
            String str3 = sg0.f545a;
            if (am1.z2(str2, str3) && !am1.z2(ff1Var.c, str3.concat("/Android/data"))) {
                findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.e70
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = i;
                        int i6 = 1;
                        int i7 = 0;
                        ff1 ff1Var2 = ff1Var;
                        a80 a80Var = this;
                        u80 u80Var = m;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                File file = new File(ff1Var2.c);
                                boolean canRead = file.canRead();
                                pm pmVar2 = a80Var.f17a;
                                if (!canRead) {
                                    fq fqVar = Scene.e;
                                    dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                                    break;
                                } else {
                                    try {
                                        Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        String B2 = am1.B2(ff1Var2.b, '.', "");
                                        MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                        Locale locale = Locale.ROOT;
                                        xk1.z(locale, "ROOT");
                                        String lowerCase2 = B2.toLowerCase(locale);
                                        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                        if (mimeTypeFromExtension == null) {
                                            mimeTypeFromExtension = "*/*";
                                        }
                                        intent.setType(mimeTypeFromExtension);
                                        intent.putExtra("android.intent.extra.STREAM", b);
                                        intent.addFlags(1);
                                        pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                        break;
                                    } catch (Exception unused) {
                                        fq fqVar2 = Scene.e;
                                        dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                        return;
                                    }
                                }
                            case 1:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                int i8 = w80.f674a;
                                pm pmVar3 = a80Var.f17a;
                                String string = pmVar3.getString(R.string.fs_rename);
                                xk1.z(string, "activity.getString(R.string.fs_rename)");
                                String string2 = pmVar3.getString(R.string.fs_rename_msg);
                                xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                                nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i7));
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                t70 t70Var = new t70(a80Var, ff1Var2, i6);
                                as0 as0Var = a80Var.d;
                                if (as0Var != null) {
                                    as0Var.g(ff1Var2, t70Var);
                                    break;
                                } else {
                                    pm pmVar4 = a80Var.f17a;
                                    ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                                    break;
                                }
                            case 3:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                                as0 as0Var2 = a80Var.e;
                                if (as0Var2 != null) {
                                    as0Var2.g(ff1Var2, t70Var2);
                                    break;
                                } else {
                                    pm pmVar5 = a80Var.f17a;
                                    ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                int i9 = w80.f674a;
                                pm pmVar6 = a80Var.f17a;
                                String string3 = pmVar6.getString(R.string.fs_unzip_file);
                                xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                                String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                                xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                                String str4 = ff1Var2.b;
                                String substring = str4.substring(0, am1.n2(str4, ".", 6));
                                xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                                break;
                            default:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                int i10 = w80.f674a;
                                pm pmVar7 = a80Var.f17a;
                                String string5 = pmVar7.getString(R.string.fs_zip_title);
                                xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                                String string6 = pmVar7.getString(R.string.fs_zip_msg);
                                xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                                nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                                break;
                        }
                    }
                });
                View findViewById3 = inflate.findViewById(R.id.file_rename);
                final int i5 = 3;
                if (size >= 3) {
                    findViewById3.setVisibility(8);
                } else {
                    findViewById3.setOnClickListener(new View.OnClickListener() { // from class: a.e70
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52 = i3;
                            int i6 = 1;
                            int i7 = 0;
                            ff1 ff1Var2 = ff1Var;
                            a80 a80Var = this;
                            u80 u80Var = m;
                            switch (i52) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    File file = new File(ff1Var2.c);
                                    boolean canRead = file.canRead();
                                    pm pmVar2 = a80Var.f17a;
                                    if (!canRead) {
                                        fq fqVar = Scene.e;
                                        dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                                        break;
                                    } else {
                                        try {
                                            Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                            Intent intent = new Intent("android.intent.action.SEND");
                                            String B2 = am1.B2(ff1Var2.b, '.', "");
                                            MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                            Locale locale = Locale.ROOT;
                                            xk1.z(locale, "ROOT");
                                            String lowerCase2 = B2.toLowerCase(locale);
                                            xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                            if (mimeTypeFromExtension == null) {
                                                mimeTypeFromExtension = "*/*";
                                            }
                                            intent.setType(mimeTypeFromExtension);
                                            intent.putExtra("android.intent.extra.STREAM", b);
                                            intent.addFlags(1);
                                            pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                            break;
                                        } catch (Exception unused) {
                                            fq fqVar2 = Scene.e;
                                            dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                            return;
                                        }
                                    }
                                case 1:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i8 = w80.f674a;
                                    pm pmVar3 = a80Var.f17a;
                                    String string = pmVar3.getString(R.string.fs_rename);
                                    xk1.z(string, "activity.getString(R.string.fs_rename)");
                                    String string2 = pmVar3.getString(R.string.fs_rename_msg);
                                    xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                                    nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i7));
                                    break;
                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var = new t70(a80Var, ff1Var2, i6);
                                    as0 as0Var = a80Var.d;
                                    if (as0Var != null) {
                                        as0Var.g(ff1Var2, t70Var);
                                        break;
                                    } else {
                                        pm pmVar4 = a80Var.f17a;
                                        ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                                        break;
                                    }
                                case 3:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                                    as0 as0Var2 = a80Var.e;
                                    if (as0Var2 != null) {
                                        as0Var2.g(ff1Var2, t70Var2);
                                        break;
                                    } else {
                                        pm pmVar5 = a80Var.f17a;
                                        ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                                        break;
                                    }
                                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i9 = w80.f674a;
                                    pm pmVar6 = a80Var.f17a;
                                    String string3 = pmVar6.getString(R.string.fs_unzip_file);
                                    xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                                    String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                                    xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                                    String str4 = ff1Var2.b;
                                    String substring = str4.substring(0, am1.n2(str4, ".", 6));
                                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                                    break;
                                default:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i10 = w80.f674a;
                                    pm pmVar7 = a80Var.f17a;
                                    String string5 = pmVar7.getString(R.string.fs_zip_title);
                                    xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                                    String string6 = pmVar7.getString(R.string.fs_zip_msg);
                                    xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                                    nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                                    break;
                            }
                        }
                    });
                }
                View findViewById4 = inflate.findViewById(R.id.file_delete);
                if (size >= 3) {
                    findViewById4.setVisibility(8);
                } else {
                    findViewById4.setOnClickListener(new d71(inflate, ff1Var, m, this));
                }
                final int i6 = 2;
                inflate.findViewById(R.id.file_copy).setOnClickListener(new View.OnClickListener() { // from class: a.e70
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i52 = i6;
                        int i62 = 1;
                        int i7 = 0;
                        ff1 ff1Var2 = ff1Var;
                        a80 a80Var = this;
                        u80 u80Var = m;
                        switch (i52) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                File file = new File(ff1Var2.c);
                                boolean canRead = file.canRead();
                                pm pmVar2 = a80Var.f17a;
                                if (!canRead) {
                                    fq fqVar = Scene.e;
                                    dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                                    break;
                                } else {
                                    try {
                                        Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        String B2 = am1.B2(ff1Var2.b, '.', "");
                                        MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                        Locale locale = Locale.ROOT;
                                        xk1.z(locale, "ROOT");
                                        String lowerCase2 = B2.toLowerCase(locale);
                                        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                        if (mimeTypeFromExtension == null) {
                                            mimeTypeFromExtension = "*/*";
                                        }
                                        intent.setType(mimeTypeFromExtension);
                                        intent.putExtra("android.intent.extra.STREAM", b);
                                        intent.addFlags(1);
                                        pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                        break;
                                    } catch (Exception unused) {
                                        fq fqVar2 = Scene.e;
                                        dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                        return;
                                    }
                                }
                            case 1:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                int i8 = w80.f674a;
                                pm pmVar3 = a80Var.f17a;
                                String string = pmVar3.getString(R.string.fs_rename);
                                xk1.z(string, "activity.getString(R.string.fs_rename)");
                                String string2 = pmVar3.getString(R.string.fs_rename_msg);
                                xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                                nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i7));
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                t70 t70Var = new t70(a80Var, ff1Var2, i62);
                                as0 as0Var = a80Var.d;
                                if (as0Var != null) {
                                    as0Var.g(ff1Var2, t70Var);
                                    break;
                                } else {
                                    pm pmVar4 = a80Var.f17a;
                                    ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                                    break;
                                }
                            case 3:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                                as0 as0Var2 = a80Var.e;
                                if (as0Var2 != null) {
                                    as0Var2.g(ff1Var2, t70Var2);
                                    break;
                                } else {
                                    pm pmVar5 = a80Var.f17a;
                                    ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                int i9 = w80.f674a;
                                pm pmVar6 = a80Var.f17a;
                                String string3 = pmVar6.getString(R.string.fs_unzip_file);
                                xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                                String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                                xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                                String str4 = ff1Var2.b;
                                String substring = str4.substring(0, am1.n2(str4, ".", 6));
                                xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                                break;
                            default:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(a80Var, "this$0");
                                xk1.A(ff1Var2, "$file");
                                u80Var.a();
                                int i10 = w80.f674a;
                                pm pmVar7 = a80Var.f17a;
                                String string5 = pmVar7.getString(R.string.fs_zip_title);
                                xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                                String string6 = pmVar7.getString(R.string.fs_zip_msg);
                                xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                                nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                                break;
                        }
                    }
                });
                View findViewById5 = inflate.findViewById(R.id.file_move);
                if (size >= 3) {
                    findViewById5.setVisibility(8);
                } else {
                    findViewById5.setOnClickListener(new View.OnClickListener() { // from class: a.e70
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52 = i5;
                            int i62 = 1;
                            int i7 = 0;
                            ff1 ff1Var2 = ff1Var;
                            a80 a80Var = this;
                            u80 u80Var = m;
                            switch (i52) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    File file = new File(ff1Var2.c);
                                    boolean canRead = file.canRead();
                                    pm pmVar2 = a80Var.f17a;
                                    if (!canRead) {
                                        fq fqVar = Scene.e;
                                        dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                                        break;
                                    } else {
                                        try {
                                            Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                            Intent intent = new Intent("android.intent.action.SEND");
                                            String B2 = am1.B2(ff1Var2.b, '.', "");
                                            MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                            Locale locale = Locale.ROOT;
                                            xk1.z(locale, "ROOT");
                                            String lowerCase2 = B2.toLowerCase(locale);
                                            xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                            if (mimeTypeFromExtension == null) {
                                                mimeTypeFromExtension = "*/*";
                                            }
                                            intent.setType(mimeTypeFromExtension);
                                            intent.putExtra("android.intent.extra.STREAM", b);
                                            intent.addFlags(1);
                                            pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                            break;
                                        } catch (Exception unused) {
                                            fq fqVar2 = Scene.e;
                                            dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                            return;
                                        }
                                    }
                                case 1:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i8 = w80.f674a;
                                    pm pmVar3 = a80Var.f17a;
                                    String string = pmVar3.getString(R.string.fs_rename);
                                    xk1.z(string, "activity.getString(R.string.fs_rename)");
                                    String string2 = pmVar3.getString(R.string.fs_rename_msg);
                                    xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                                    nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i7));
                                    break;
                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var = new t70(a80Var, ff1Var2, i62);
                                    as0 as0Var = a80Var.d;
                                    if (as0Var != null) {
                                        as0Var.g(ff1Var2, t70Var);
                                        break;
                                    } else {
                                        pm pmVar4 = a80Var.f17a;
                                        ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                                        break;
                                    }
                                case 3:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                                    as0 as0Var2 = a80Var.e;
                                    if (as0Var2 != null) {
                                        as0Var2.g(ff1Var2, t70Var2);
                                        break;
                                    } else {
                                        pm pmVar5 = a80Var.f17a;
                                        ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                                        break;
                                    }
                                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i9 = w80.f674a;
                                    pm pmVar6 = a80Var.f17a;
                                    String string3 = pmVar6.getString(R.string.fs_unzip_file);
                                    xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                                    String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                                    xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                                    String str4 = ff1Var2.b;
                                    String substring = str4.substring(0, am1.n2(str4, ".", 6));
                                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                                    break;
                                default:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i10 = w80.f674a;
                                    pm pmVar7 = a80Var.f17a;
                                    String string5 = pmVar7.getString(R.string.fs_zip_title);
                                    xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                                    String string6 = pmVar7.getString(R.string.fs_zip_msg);
                                    xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                                    nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                                    break;
                            }
                        }
                    });
                }
                findViewById = inflate.findViewById(R.id.file_unzip);
                lowerCase = am1.B2(ff1Var.b, '.', "").toLowerCase(Locale.ROOT);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!xk1.g(lowerCase, "zip") || xk1.g(lowerCase, "jar") || xk1.g(lowerCase, "apk") || xk1.g(lowerCase, "apks")) {
                    findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.e70
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52 = i4;
                            int i62 = 1;
                            int i7 = 0;
                            ff1 ff1Var2 = ff1Var;
                            a80 a80Var = this;
                            u80 u80Var = m;
                            switch (i52) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    File file = new File(ff1Var2.c);
                                    boolean canRead = file.canRead();
                                    pm pmVar2 = a80Var.f17a;
                                    if (!canRead) {
                                        fq fqVar = Scene.e;
                                        dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                                        break;
                                    } else {
                                        try {
                                            Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                            Intent intent = new Intent("android.intent.action.SEND");
                                            String B2 = am1.B2(ff1Var2.b, '.', "");
                                            MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                            Locale locale = Locale.ROOT;
                                            xk1.z(locale, "ROOT");
                                            String lowerCase2 = B2.toLowerCase(locale);
                                            xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                            if (mimeTypeFromExtension == null) {
                                                mimeTypeFromExtension = "*/*";
                                            }
                                            intent.setType(mimeTypeFromExtension);
                                            intent.putExtra("android.intent.extra.STREAM", b);
                                            intent.addFlags(1);
                                            pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                            break;
                                        } catch (Exception unused) {
                                            fq fqVar2 = Scene.e;
                                            dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                            return;
                                        }
                                    }
                                case 1:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i8 = w80.f674a;
                                    pm pmVar3 = a80Var.f17a;
                                    String string = pmVar3.getString(R.string.fs_rename);
                                    xk1.z(string, "activity.getString(R.string.fs_rename)");
                                    String string2 = pmVar3.getString(R.string.fs_rename_msg);
                                    xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                                    nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i7));
                                    break;
                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var = new t70(a80Var, ff1Var2, i62);
                                    as0 as0Var = a80Var.d;
                                    if (as0Var != null) {
                                        as0Var.g(ff1Var2, t70Var);
                                        break;
                                    } else {
                                        pm pmVar4 = a80Var.f17a;
                                        ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                                        break;
                                    }
                                case 3:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                                    as0 as0Var2 = a80Var.e;
                                    if (as0Var2 != null) {
                                        as0Var2.g(ff1Var2, t70Var2);
                                        break;
                                    } else {
                                        pm pmVar5 = a80Var.f17a;
                                        ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                                        break;
                                    }
                                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i9 = w80.f674a;
                                    pm pmVar6 = a80Var.f17a;
                                    String string3 = pmVar6.getString(R.string.fs_unzip_file);
                                    xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                                    String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                                    xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                                    String str4 = ff1Var2.b;
                                    String substring = str4.substring(0, am1.n2(str4, ".", 6));
                                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                                    break;
                                default:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i10 = w80.f674a;
                                    pm pmVar7 = a80Var.f17a;
                                    String string5 = pmVar7.getString(R.string.fs_zip_title);
                                    xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                                    String string6 = pmVar7.getString(R.string.fs_zip_msg);
                                    xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                                    nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                                    break;
                            }
                        }
                    });
                } else {
                    findViewById.setVisibility(8);
                }
                View findViewById6 = inflate.findViewById(R.id.file_compress);
                if (z) {
                    findViewById6.setVisibility(8);
                } else {
                    final int i7 = 5;
                    findViewById6.setOnClickListener(new View.OnClickListener() { // from class: a.e70
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52 = i7;
                            int i62 = 1;
                            int i72 = 0;
                            ff1 ff1Var2 = ff1Var;
                            a80 a80Var = this;
                            u80 u80Var = m;
                            switch (i52) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    File file = new File(ff1Var2.c);
                                    boolean canRead = file.canRead();
                                    pm pmVar2 = a80Var.f17a;
                                    if (!canRead) {
                                        fq fqVar = Scene.e;
                                        dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                                        break;
                                    } else {
                                        try {
                                            Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                            Intent intent = new Intent("android.intent.action.SEND");
                                            String B2 = am1.B2(ff1Var2.b, '.', "");
                                            MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                            Locale locale = Locale.ROOT;
                                            xk1.z(locale, "ROOT");
                                            String lowerCase2 = B2.toLowerCase(locale);
                                            xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                            if (mimeTypeFromExtension == null) {
                                                mimeTypeFromExtension = "*/*";
                                            }
                                            intent.setType(mimeTypeFromExtension);
                                            intent.putExtra("android.intent.extra.STREAM", b);
                                            intent.addFlags(1);
                                            pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                            break;
                                        } catch (Exception unused) {
                                            fq fqVar2 = Scene.e;
                                            dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                            return;
                                        }
                                    }
                                case 1:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i8 = w80.f674a;
                                    pm pmVar3 = a80Var.f17a;
                                    String string = pmVar3.getString(R.string.fs_rename);
                                    xk1.z(string, "activity.getString(R.string.fs_rename)");
                                    String string2 = pmVar3.getString(R.string.fs_rename_msg);
                                    xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                                    nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i72));
                                    break;
                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var = new t70(a80Var, ff1Var2, i62);
                                    as0 as0Var = a80Var.d;
                                    if (as0Var != null) {
                                        as0Var.g(ff1Var2, t70Var);
                                        break;
                                    } else {
                                        pm pmVar4 = a80Var.f17a;
                                        ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                                        break;
                                    }
                                case 3:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                                    as0 as0Var2 = a80Var.e;
                                    if (as0Var2 != null) {
                                        as0Var2.g(ff1Var2, t70Var2);
                                        break;
                                    } else {
                                        pm pmVar5 = a80Var.f17a;
                                        ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                                        break;
                                    }
                                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i9 = w80.f674a;
                                    pm pmVar6 = a80Var.f17a;
                                    String string3 = pmVar6.getString(R.string.fs_unzip_file);
                                    xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                                    String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                                    xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                                    String str4 = ff1Var2.b;
                                    String substring = str4.substring(0, am1.n2(str4, ".", 6));
                                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                                    break;
                                default:
                                    xk1.A(u80Var, "$dialog");
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    u80Var.a();
                                    int i10 = w80.f674a;
                                    pm pmVar7 = a80Var.f17a;
                                    String string5 = pmVar7.getString(R.string.fs_zip_title);
                                    xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                                    String string6 = pmVar7.getString(R.string.fs_zip_msg);
                                    xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                                    nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                                    break;
                            }
                        }
                    });
                }
                View findViewById7 = inflate.findViewById(R.id.file_stat);
                if (z) {
                    findViewById7.setVisibility(8);
                    return;
                } else {
                    findViewById7.setOnClickListener(new View.OnClickListener(this) { // from class: a.d70
                        public final /* synthetic */ a80 d;

                        {
                            this.d = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42 = i3;
                            ff1 ff1Var2 = ff1Var;
                            a80 a80Var = this.d;
                            switch (i42) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    a80Var.d(ff1Var2.b);
                                    break;
                                default:
                                    xk1.A(a80Var, "this$0");
                                    xk1.A(ff1Var2, "$file");
                                    pm pmVar2 = a80Var.f17a;
                                    Intent intent = new Intent(pmVar2, (Class<?>) ActivityFilesTreemap.class);
                                    intent.putExtra("dir", ff1Var2.c);
                                    pmVar2.startActivity(intent);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        findViewById2.setVisibility(8);
        View findViewById32 = inflate.findViewById(R.id.file_rename);
        final int i52 = 3;
        if (size >= 3) {
        }
        View findViewById42 = inflate.findViewById(R.id.file_delete);
        if (size >= 3) {
        }
        final int i62 = 2;
        inflate.findViewById(R.id.file_copy).setOnClickListener(new View.OnClickListener() { // from class: a.e70
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i522 = i62;
                int i622 = 1;
                int i72 = 0;
                ff1 ff1Var2 = ff1Var;
                a80 a80Var = this;
                u80 u80Var = m;
                switch (i522) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        File file = new File(ff1Var2.c);
                        boolean canRead = file.canRead();
                        pm pmVar2 = a80Var.f17a;
                        if (!canRead) {
                            fq fqVar = Scene.e;
                            dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                            break;
                        } else {
                            try {
                                Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                Intent intent = new Intent("android.intent.action.SEND");
                                String B2 = am1.B2(ff1Var2.b, '.', "");
                                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                Locale locale = Locale.ROOT;
                                xk1.z(locale, "ROOT");
                                String lowerCase2 = B2.toLowerCase(locale);
                                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                if (mimeTypeFromExtension == null) {
                                    mimeTypeFromExtension = "*/*";
                                }
                                intent.setType(mimeTypeFromExtension);
                                intent.putExtra("android.intent.extra.STREAM", b);
                                intent.addFlags(1);
                                pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                break;
                            } catch (Exception unused) {
                                fq fqVar2 = Scene.e;
                                dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                return;
                            }
                        }
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        int i8 = w80.f674a;
                        pm pmVar3 = a80Var.f17a;
                        String string = pmVar3.getString(R.string.fs_rename);
                        xk1.z(string, "activity.getString(R.string.fs_rename)");
                        String string2 = pmVar3.getString(R.string.fs_rename_msg);
                        xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                        nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i72));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        t70 t70Var = new t70(a80Var, ff1Var2, i622);
                        as0 as0Var = a80Var.d;
                        if (as0Var != null) {
                            as0Var.g(ff1Var2, t70Var);
                            break;
                        } else {
                            pm pmVar4 = a80Var.f17a;
                            ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                            break;
                        }
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                        as0 as0Var2 = a80Var.e;
                        if (as0Var2 != null) {
                            as0Var2.g(ff1Var2, t70Var2);
                            break;
                        } else {
                            pm pmVar5 = a80Var.f17a;
                            ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        int i9 = w80.f674a;
                        pm pmVar6 = a80Var.f17a;
                        String string3 = pmVar6.getString(R.string.fs_unzip_file);
                        xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                        String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                        xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                        String str4 = ff1Var2.b;
                        String substring = str4.substring(0, am1.n2(str4, ".", 6));
                        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        int i10 = w80.f674a;
                        pm pmVar7 = a80Var.f17a;
                        String string5 = pmVar7.getString(R.string.fs_zip_title);
                        xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                        String string6 = pmVar7.getString(R.string.fs_zip_msg);
                        xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                        nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                        break;
                }
            }
        });
        View findViewById52 = inflate.findViewById(R.id.file_move);
        if (size >= 3) {
        }
        findViewById = inflate.findViewById(R.id.file_unzip);
        lowerCase = am1.B2(ff1Var.b, '.', "").toLowerCase(Locale.ROOT);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (xk1.g(lowerCase, "zip")) {
        }
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.e70
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i522 = i4;
                int i622 = 1;
                int i72 = 0;
                ff1 ff1Var2 = ff1Var;
                a80 a80Var = this;
                u80 u80Var = m;
                switch (i522) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        File file = new File(ff1Var2.c);
                        boolean canRead = file.canRead();
                        pm pmVar2 = a80Var.f17a;
                        if (!canRead) {
                            fq fqVar = Scene.e;
                            dl1.o(pmVar2, R.string.fs_share_unreadable, "activity.getString(R.string.fs_share_unreadable)", 0);
                            break;
                        } else {
                            try {
                                Uri b = FileProvider.b(pmVar2, pmVar2.getPackageName() + ".fileprovider", file);
                                Intent intent = new Intent("android.intent.action.SEND");
                                String B2 = am1.B2(ff1Var2.b, '.', "");
                                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                Locale locale = Locale.ROOT;
                                xk1.z(locale, "ROOT");
                                String lowerCase2 = B2.toLowerCase(locale);
                                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase2);
                                if (mimeTypeFromExtension == null) {
                                    mimeTypeFromExtension = "*/*";
                                }
                                intent.setType(mimeTypeFromExtension);
                                intent.putExtra("android.intent.extra.STREAM", b);
                                intent.addFlags(1);
                                pmVar2.startActivity(Intent.createChooser(intent, pmVar2.getString(R.string.fs_share_file)));
                                break;
                            } catch (Exception unused) {
                                fq fqVar2 = Scene.e;
                                dl1.o(pmVar2, R.string.fs_share_failed, "activity.getString(R.string.fs_share_failed)", 0);
                                return;
                            }
                        }
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        int i8 = w80.f674a;
                        pm pmVar3 = a80Var.f17a;
                        String string = pmVar3.getString(R.string.fs_rename);
                        xk1.z(string, "activity.getString(R.string.fs_rename)");
                        String string2 = pmVar3.getString(R.string.fs_rename_msg);
                        xk1.z(string2, "activity.getString(R.string.fs_rename_msg)");
                        nv1.I(pmVar3, string, string2, ff1Var2.b, new t70(a80Var, ff1Var2, i72));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        t70 t70Var = new t70(a80Var, ff1Var2, i622);
                        as0 as0Var = a80Var.d;
                        if (as0Var != null) {
                            as0Var.g(ff1Var2, t70Var);
                            break;
                        } else {
                            pm pmVar4 = a80Var.f17a;
                            ((al0) pmVar4).b(pmVar4.getString(R.string.fs_copy_to), t70Var);
                            break;
                        }
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        t70 t70Var2 = new t70(a80Var, ff1Var2, 2);
                        as0 as0Var2 = a80Var.e;
                        if (as0Var2 != null) {
                            as0Var2.g(ff1Var2, t70Var2);
                            break;
                        } else {
                            pm pmVar5 = a80Var.f17a;
                            ((al0) pmVar5).b(pmVar5.getString(R.string.fs_move_to), t70Var2);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        int i9 = w80.f674a;
                        pm pmVar6 = a80Var.f17a;
                        String string3 = pmVar6.getString(R.string.fs_unzip_file);
                        xk1.z(string3, "activity.getString(R.string.fs_unzip_file)");
                        String string4 = pmVar6.getString(R.string.fs_unzip_msg);
                        xk1.z(string4, "activity.getString(R.string.fs_unzip_msg)");
                        String str4 = ff1Var2.b;
                        String substring = str4.substring(0, am1.n2(str4, ".", 6));
                        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        nv1.I(pmVar6, string3, string4, substring, new t70(ff1Var2, a80Var, 3));
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(a80Var, "this$0");
                        xk1.A(ff1Var2, "$file");
                        u80Var.a();
                        int i10 = w80.f674a;
                        pm pmVar7 = a80Var.f17a;
                        String string5 = pmVar7.getString(R.string.fs_zip_title);
                        xk1.z(string5, "activity.getString(R.string.fs_zip_title)");
                        String string6 = pmVar7.getString(R.string.fs_zip_msg);
                        xk1.z(string6, "activity.getString(R.string.fs_zip_msg)");
                        nv1.I(pmVar7, string5, string6, wk1.e(ff1Var2.b, ".zip"), new t70(ff1Var2, a80Var, 4));
                        break;
                }
            }
        });
        View findViewById62 = inflate.findViewById(R.id.file_compress);
        if (z) {
        }
        View findViewById72 = inflate.findViewById(R.id.file_stat);
        if (z) {
        }
    }
}
