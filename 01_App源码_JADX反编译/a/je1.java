package a;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class je1 {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f279a;
    public final Configuration b;
    public final int c;

    public je1(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f279a = colorStateList;
        this.b = configuration;
        this.c = theme == null ? 0 : theme.hashCode();
    }
}
