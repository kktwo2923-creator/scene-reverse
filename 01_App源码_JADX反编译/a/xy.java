package a;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* loaded from: classes.dex */
public final class xy implements wy, yy {
    public final /* synthetic */ int c = 1;
    public final ClipData d;
    public final int e;
    public int f;
    public Uri g;
    public Bundle h;

    public xy(xy xyVar) {
        ClipData clipData = xyVar.d;
        clipData.getClass();
        this.d = clipData;
        int i = xyVar.e;
        if (i < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 5));
        }
        if (i > 5) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 5));
        }
        this.e = i;
        int i2 = xyVar.f;
        if ((i2 & 1) == i2) {
            this.f = i2;
            this.g = xyVar.g;
            this.h = xyVar.h;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }

    public xy(ClipData clipData, int i) {
        this.d = clipData;
        this.e = i;
    }

    @Override // a.wy
    public final zy a() {
        return new zy(new xy(this));
    }

    @Override // a.wy
    public final void b(Bundle bundle) {
        this.h = bundle;
    }

    @Override // a.yy
    public final ClipData c() {
        return this.d;
    }

    @Override // a.wy
    public final void d(Uri uri) {
        this.g = uri;
    }

    @Override // a.wy
    public final void e(int i) {
        this.f = i;
    }

    @Override // a.yy
    public final int f() {
        return this.f;
    }

    @Override // a.yy
    public final ContentInfo j() {
        return null;
    }

    @Override // a.yy
    public final int n() {
        return this.e;
    }

    public final String toString() {
        String str;
        switch (this.c) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.d.getDescription());
                sb.append(", source=");
                int i = this.e;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.f;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (this.g == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + this.g.toString().length() + ")";
                }
                sb.append(str);
                return dl1.k(sb, this.h != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }
}
