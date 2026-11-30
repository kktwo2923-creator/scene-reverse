// sub_30b810 at 0x30b810, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b810()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b878:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x698e68;
    if (x2 >= 0x44 /* unsigned */) {
label_30b86c:
        sub_36bea0(0x44);
        goto label_30b878;
    }
    x3 += 0xa00;
    w2 = *(void*)(x3 + (x2 << 1));
    if ((x2 & 0x3ff) != 0) {
        sub_365130("", 0x36);
        goto label_30b86c;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

