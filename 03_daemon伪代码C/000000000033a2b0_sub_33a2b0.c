// sub_33a2b0 at 0x33a2b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33a2b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    w1 = *(uint64_t*)0x698346;
    if (((w1 >> 0) & 1) != 0) {
        w1 = *(uint64_t*)0x6e65ad;
        if (((w1 >> 0) & 1) == 0) {
            x0 = 1;
            sub_33b060(w0);
        }
    }
    sub_34b3f0(xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

