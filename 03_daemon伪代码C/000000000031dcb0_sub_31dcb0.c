// sub_31dcb0 at 0x31dcb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31dcb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31dd14:
            sub_369b70(x0, w1, w2, x30);
            x0 = stack_8;
            w1 = stack_10;
            w2 = stack_11;
            continue;
        }
    }
label_31dccc:
    if (((w2 >> 0) & 1) != 0) {
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
        *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
        *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
        *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
        *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
        *(void*)(x0 + 0x60)[0] = xzr; *(void*)(x0 + 0x60)[1] = xzr;
        *(void*)(x0 + 0x70)[0] = xzr; *(void*)(x0 + 0x70)[1] = xzr;
    }
    *(void*)(x0 + 0x7f) = w1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        sub_365130("nvalid freefailed to get or create weak handleattempt to clear non-empty span setruntime: close polldesc w/o unblockrunt...", 0x23);
        goto label_31dd14;
    }
    goto label_31dccc;
}

