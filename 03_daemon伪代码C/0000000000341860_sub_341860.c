// sub_341860 at 0x341860, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_341860()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 8);
    stack_20 = x2;
    x0 = *(void*)(x2)[0]; x1 = *(void*)(x2)[1];
    sub_34e350();
    x2 = stack_20;
    *(void*)(x2) = xzr;
    *(void*)(x2 + 8)[0] = xzr; *(void*)(x2 + 8)[1] = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

