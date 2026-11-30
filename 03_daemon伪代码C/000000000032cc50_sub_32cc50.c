// sub_32cc50 at 0x32cc50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32cc50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    sub_3133d0(xzr, 0x20000000, "", 14);
    x4 = 0x4000000;
    x5 = stack_38;
    *(void*)(x5 + 8)[0] = x4; *(void*)(x5 + 8)[1] = x4;
    w4 = *(uint64_t*)0x6e5aa0;
    if (w4 != 0) {
        x0 = sub_36bbd0(x0, *(void*)(x5));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
    }
    *(void*)(x5) = x0;
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

