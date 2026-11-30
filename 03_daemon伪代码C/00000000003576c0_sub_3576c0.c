// sub_3576c0 at 0x3576c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3576c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x2 += 0x384;
    w2 = *(uint64_t*)0x697384;
    x3 = *(void*)(x28 + 0x30);
    w4 = *(void*)(x3 + 0x122);
    x5 = x4;
    if (w5 == 0) {
        w3 = *(void*)(x3 + 0xf4);
        __asm("ubfx x4, x2, #0x2, #0x1e");
        x3 = 2;
        __asm("csel x2, x3, x4, hs");
    } else {
        x2 = x4;
    }
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xb8);
    x4 = sp + 16;
    *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
    *(void*)(x4 + 16)[0] = xzr; *(void*)(x4 + 16)[1] = xzr;
    *(void*)(x4 + 0x20) = xzr;
    x5 = &sub_357770;
    stack_10[0] = x5; stack_10[1] = x0;
    stack_20[0] = x3; stack_20[1] = x1;
    sub_338140(x4, x1, w2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

