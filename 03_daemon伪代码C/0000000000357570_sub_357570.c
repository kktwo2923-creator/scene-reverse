// sub_357570 at 0x357570, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357570()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x50;
        if (x17 <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_d0 = x30;
    stack_8 = x29;
    x4 = *(void*)(x26 + 0x18)[0]; x6 = *(void*)(x26 + 0x18)[1];
    stack_c0 = x6;
    x6 = *(void*)(x26 + 0x28)[0]; x7 = *(void*)(x26 + 0x28)[1];
    stack_a0 = x6;
    stack_b8 = x7;
    x6 = *(void*)(x26 + 0x38)[0]; x7 = *(void*)(x26 + 0x38)[1];
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    x0 = sp + 0x40;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
    *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
    *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
    *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
    *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
    sub_356850(x0, x1, x2, xzr, x4, 2, x6, x7);
    x0 = sub_3571d0(sp + 0x40, stack_a0, stack_b8, stack_a8, stack_b0);
    x6 = stack_c0;
    *(void*)(x6) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

