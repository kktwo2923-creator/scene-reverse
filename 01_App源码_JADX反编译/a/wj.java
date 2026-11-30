package a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.io.File;

/* loaded from: classes.dex */
public final class wj extends wb1 {
    public File[] f;
    public final Runnable g;
    public File h;
    public File i;
    public final ta1 j;
    public final String k;
    public boolean l;
    public final String m;
    public final boolean n = true;
    public boolean o;

    public wj(File file, lx lxVar, ta1 ta1Var, String str) {
        this.m = "/";
        String absolutePath = file.getAbsolutePath();
        xk1.z(absolutePath, "rootDir.absolutePath");
        this.m = absolutePath;
        this.g = lxVar;
        this.j = ta1Var;
        if (str != null) {
            if (am1.z2(str, ".")) {
                this.k = str;
            } else {
                this.k = ".".concat(str);
            }
        }
        q(file);
    }

    @Override // a.wb1
    public final int c() {
        if (this.l) {
            File[] fileArr = this.f;
            return (fileArr != null ? fileArr.length : 0) + 1;
        }
        File[] fileArr2 = this.f;
        if (fileArr2 != null) {
            return fileArr2.length;
        }
        return 0;
    }

    @Override // a.wb1
    public final int e(int i) {
        if (this.l && i == 0) {
            return 0;
        }
        File p = p(i);
        xk1.y(p, "null cannot be cast to non-null type java.io.File");
        return p.isDirectory() ? 1 : 2;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        String m;
        rj rjVar = (rj) vc1Var;
        boolean z = this.l;
        TextView textView = rjVar.v;
        ImageView imageView = rjVar.u;
        TextView textView2 = rjVar.w;
        if (z && i == 0) {
            textView.setText("...");
            textView2.setText("");
            imageView.setImageResource(R.drawable.folder);
            return;
        }
        File p = p(i);
        xk1.y(p, "null cannot be cast to non-null type java.io.File");
        textView.setText(p.getName());
        textView2.setText("");
        int e = e(i);
        if (e == 1) {
            imageView.setImageResource(R.drawable.folder);
            return;
        }
        if (e != 2) {
            return;
        }
        imageView.setImageResource(R.drawable.file);
        long length = p.length();
        if (length < 1024) {
            m = length + "B";
        } else {
            m = length < 1048576 ? dl1.m(new Object[]{dl1.m(new Object[]{Double.valueOf(length / 1024.0d)}, 1, "%.2f", "format(format, *args)")}, 1, "%sKB", "format(format, *args)") : length < 1073741824 ? dl1.m(new Object[]{dl1.m(new Object[]{Double.valueOf(length / 1048576.0d)}, 1, "%.2f", "format(format, *args)")}, 1, "%sMB", "format(format, *args)") : dl1.m(new Object[]{dl1.m(new Object[]{Double.valueOf(length / 1.073741824E9d)}, 1, "%.2f", "format(format, *args)")}, 1, "%sGB", "format(format, *args)");
        }
        textView2.setText(m);
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(recyclerView.getContext()).inflate((i == 0 || i == 1) ? R.layout.list_item_dir : R.layout.list_item_file, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "view");
        return new rj(this, inflate);
    }

    public final File p(int i) {
        if (!this.l) {
            File[] fileArr = this.f;
            xk1.x(fileArr);
            return fileArr[i];
        }
        if (i != 0) {
            File[] fileArr2 = this.f;
            xk1.x(fileArr2);
            return fileArr2[i - 1];
        }
        File file = this.h;
        xk1.x(file);
        File parentFile = file.getParentFile();
        xk1.x(parentFile);
        return parentFile;
    }

    public final void q(File file) {
        ta1 ta1Var = this.j;
        xk1.x(ta1Var);
        fq fqVar = Scene.e;
        String string = nv1.u().getString(R.string.loading);
        xk1.z(string, "Scene.context.getString(R.string.loading)");
        ta1Var.b(string);
        q30.K0(q30.b(za0.b), null, new vj(file, this, null), 3);
    }
}
