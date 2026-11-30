// sub_33c4d0 at 0x33c4d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33c4d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33c5d4:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_33c564:
    x1 = *(void*)(x1 + 0x30);
    sub_343390(*(void*)(x1 + 0xd8));
    x1 = stack_20;
    x1 = *(void*)(x1 + 0x30);
    *(void*)(x1 + 0xd8) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x180);
    if (x3 == 0) {
label_33c5c0:
        sub_365130("/background/cgroup.procspm install-write %s 失败: %v (%s)警告: restorecon 失败: %v (%s)\n/data/data/com.omarea.vtools/files/per...", 0x21);
        goto label_33c5d4;
    }
    x3 = *(void*)(x3 + 0xd0);
    if (x3 != x2) {
        goto label_33c5c0;
    }
    stack_20 = x28;
    x1 = *(void*)(x2 + 0xd0);
    if (x1 != 0) {
        sub_3435a0();
        sub_33c0c0();
    }
    sub_343710(1);
    stack_18 = x28;
    x1 = *(void*)(x28 + 0x30);
    x27 = *(void*)(x1);
    sub_30b410(x1 + 0x158);
    x1 = stack_18;
    x1 = *(void*)(x1 + 0x30);
    *(void*)(x1 + 0x158) = xzr;
    x1 = stack_20;
    x2 = *(void*)(x1 + 0x30);
    x2 = *(void*)(x2 + 0x180);
    x27 = *(void*)(x2);
    x2 += 0x90;
    w2 = *(void*)(x2);
    x2 &= -0x1001;
    if (w2 != 1) {
        x2 = *(void*)(x1 + 0x30);
        x2 = *(void*)(x2 + 0x180);
        x27 = *(void*)(x2);
        x2 += 0x90;
        w2 = *(void*)(x2);
        x27 = *(void*)(x28);
        x2 = x28 + 0x90;
        sub_365130("", 0x19, *(void*)(x2));
        goto label_33c5c0;
    }
    goto label_33c564;
}

